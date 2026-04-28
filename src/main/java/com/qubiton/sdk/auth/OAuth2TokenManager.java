package com.qubiton.sdk.auth;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qubiton.sdk.exceptions.QubitonAuthException;
import com.qubiton.sdk.exceptions.QubitonException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Exchanges a QubitOn subscription key + secret pair for a short-lived JWE access token.
 *
 * <p>Note: this is <strong>not</strong> standard OAuth 2.0 client_credentials. The QubitOn
 * token endpoint accepts a JSON body of {@code {"key": "...", "secret": "..."}} and returns
 * {@code {"token": "...", "expiresInSeconds": N, "subscriptionName": "..."}}. The token is
 * an encrypted JWT (JWE) that callers send via the {@code Authorization: Bearer} header.
 *
 * <p>Tokens are cached and refreshed 30s before expiry. The cache is also exposed as
 * {@link #invalidate()} so the client can drop a stale token in response to a 401.
 *
 * <p>Concurrency: cached-token reads are lock-free via {@link AtomicReference}. Refreshes are
 * coalesced via a single in-flight {@link CompletableFuture} — the first thread that observes
 * an expired/missing token CAS-installs an {@code in-flight} future and performs the network
 * call; concurrent callers join the same future without holding any monitor.
 */
public final class OAuth2TokenManager {
    private static final long REFRESH_SKEW_MILLIS = 30_000L;
    /**
     * Default OAuth retry budget. Lowered to 2 (1 initial + 1 retry) so the OAuth retry budget
     * is independent from the main client's retry budget — a single API call that incurs a
     * 401 + token refresh + retry no longer multiplies into 9 attempts (3 client x 3 OAuth).
     */
    private static final int DEFAULT_MAX_ATTEMPTS = 2;
    private static final Duration DEFAULT_MAX_BACKOFF = Duration.ofSeconds(30);

    private final String clientId;
    private final String clientSecret;
    private final String tokenUrl;
    private final HttpClient http;
    private final ObjectMapper json;
    private final Duration timeout;
    private final int maxAttempts;
    private final Duration maxBackoff;
    private final String userAgent;

    private final AtomicReference<TokenCache> cache = new AtomicReference<>(null);
    /** In-flight refresh future, used to coalesce concurrent callers. */
    private final AtomicReference<CompletableFuture<TokenCache>> inFlight = new AtomicReference<>(null);

    /**
     * Backwards-compatible constructor (no retry / no UA override). Defaults to 3 attempts and
     * a 30s max backoff.
     */
    public OAuth2TokenManager(String clientId, String clientSecret, String tokenUrl,
                              HttpClient http, ObjectMapper json, Duration timeout) {
        this(clientId, clientSecret, tokenUrl, http, json, timeout,
                DEFAULT_MAX_ATTEMPTS, DEFAULT_MAX_BACKOFF, defaultUserAgent());
    }

    /**
     * Full constructor.
     *
     * @param clientId     the subscription key
     * @param clientSecret the consumer secret
     * @param tokenUrl     the absolute URL of the {@code /api/oauth/token} endpoint
     * @param http         shared HTTP client
     * @param json         shared Jackson object mapper
     * @param timeout      per-request timeout for token exchange (defaults to 30s when null)
     * @param maxAttempts  maximum HTTP attempts (1 initial + retries); 1 disables retry
     * @param maxBackoff   hard cap on backoff between retries
     * @param userAgent    User-Agent header to send with the token request
     */
    public OAuth2TokenManager(String clientId, String clientSecret, String tokenUrl,
                              HttpClient http, ObjectMapper json, Duration timeout,
                              int maxAttempts, Duration maxBackoff, String userAgent) {
        if (clientId == null || clientId.isEmpty()) {
            throw new QubitonAuthException(0,
                    "OAuth clientId must not be null or empty",
                    Collections.emptyMap());
        }
        if (clientSecret == null || clientSecret.isEmpty()) {
            throw new QubitonAuthException(0,
                    "OAuth clientSecret must not be null or empty",
                    Collections.emptyMap());
        }
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenUrl = tokenUrl;
        this.http = http;
        this.json = json;
        this.timeout = timeout == null ? Duration.ofSeconds(30) : timeout;
        this.maxAttempts = maxAttempts < 1 ? 1 : maxAttempts;
        this.maxBackoff = maxBackoff == null ? DEFAULT_MAX_BACKOFF : maxBackoff;
        this.userAgent = userAgent == null || userAgent.isEmpty() ? defaultUserAgent() : userAgent;
    }

    /**
     * Returns a valid bearer token, exchanging credentials for a fresh one if the cache is
     * empty or within 30 seconds of expiry. Lock-free for cache hits; concurrent misses share
     * a single in-flight refresh.
     *
     * @return non-null bearer token string
     * @throws QubitonAuthException if the exchange fails or returns no token
     */
    public String getToken() {
        TokenCache snap = cache.get();
        long now = System.currentTimeMillis();
        if (snap != null && now < snap.expiresAtMillis - REFRESH_SKEW_MILLIS) {
            return snap.token;
        }
        return refresh(now).token;
    }

    /**
     * Invalidates the cached token. Callers should invoke this when they receive a 401 with
     * a previously valid token; the next call to {@link #getToken()} will fetch a fresh one.
     *
     * <p>Uses CAS so an in-flight refresh that has just installed a new token isn't clobbered
     * — only the snapshot the caller observed is invalidated.
     */
    public void invalidate() {
        TokenCache observed = cache.get();
        if (observed != null) {
            cache.compareAndSet(observed, null);
        }
    }

    /**
     * Variant that invalidates only if the supplied token matches the cache. Useful when a
     * caller observed a 401 with a specific token and wants to avoid clobbering a fresh token
     * that another thread has just installed.
     */
    public void invalidateIfTokenMatches(String observedToken) {
        if (observedToken == null) return;
        TokenCache snap = cache.get();
        if (snap != null && observedToken.equals(snap.token)) {
            cache.compareAndSet(snap, null);
        }
    }

    /**
     * @return the {@code subscriptionName} returned by the most recent successful exchange,
     * or {@code null} if no successful exchange has occurred yet (or the server omitted it).
     */
    public String getSubscriptionName() {
        TokenCache snap = cache.get();
        return snap == null ? null : snap.subscriptionName;
    }

    /**
     * Coalesces concurrent refresh callers via a single in-flight {@link CompletableFuture}.
     * Returns the resulting cache snapshot.
     */
    private TokenCache refresh(long observedAt) {
        // Fast-path: another thread refreshed while we observed staleness.
        TokenCache snap = cache.get();
        if (snap != null && observedAt < snap.expiresAtMillis - REFRESH_SKEW_MILLIS) {
            return snap;
        }

        // CAS-install a single in-flight refresh future.
        CompletableFuture<TokenCache> existing = inFlight.get();
        if (existing != null) {
            return joinFuture(existing);
        }
        CompletableFuture<TokenCache> mine = new CompletableFuture<>();
        if (!inFlight.compareAndSet(null, mine)) {
            return joinFuture(inFlight.get());
        }
        try {
            TokenCache fresh = doExchangeWithRetry();
            cache.set(fresh);
            mine.complete(fresh);
            return fresh;
        } catch (Throwable t) {
            mine.completeExceptionally(t);
            if (t instanceof RuntimeException) throw (RuntimeException) t;
            throw new QubitonAuthException(0, "OAuth refresh failed: " + t.getMessage(),
                    Collections.emptyMap(), t);
        } finally {
            inFlight.compareAndSet(mine, null);
        }
    }

    private TokenCache joinFuture(CompletableFuture<TokenCache> f) {
        try {
            return f.get();
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new QubitonException(0, "OAuth refresh interrupted", ie);
        } catch (ExecutionException ee) {
            Throwable cause = ee.getCause() != null ? ee.getCause() : ee;
            if (cause instanceof RuntimeException) throw (RuntimeException) cause;
            throw new QubitonAuthException(0,
                    "OAuth refresh failed: " + cause.getMessage(),
                    Collections.emptyMap(), cause);
        }
    }

    private TokenCache doExchangeWithRetry() {
        byte[] bodyBytes;
        try {
            bodyBytes = json.writeValueAsBytes(Map.of(
                    "key", clientId,
                    "secret", clientSecret));
        } catch (JsonProcessingException e) {
            throw new QubitonException(0,
                    "Failed to serialize OAuth credentials: " + e.getMessage(), e);
        }

        Throwable lastFailure = null;
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            HttpRequest req = HttpRequest.newBuilder(URI.create(tokenUrl))
                    .timeout(timeout)
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .header("Accept-Encoding", "identity")
                    .header("User-Agent", userAgent)
                    .POST(HttpRequest.BodyPublishers.ofByteArray(bodyBytes))
                    .build();

            HttpResponse<byte[]> resp;
            try {
                resp = http.send(req, HttpResponse.BodyHandlers.ofByteArray());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new QubitonException(0, "OAuth token request interrupted", e);
            } catch (java.net.http.HttpTimeoutException te) {
                lastFailure = te;
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt));
                    continue;
                }
                throw new QubitonAuthException(0,
                        "OAuth token request timed out after " + maxAttempts + " attempts",
                        Collections.emptyMap(), te);
            } catch (IOException io) {
                lastFailure = io;
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt));
                    continue;
                }
                throw new QubitonAuthException(0,
                        "OAuth token request failed: " + io.getClass().getSimpleName()
                                + ": " + io.getMessage(),
                        Collections.emptyMap(), io);
            }

            int sc = resp.statusCode();
            byte[] respBody = resp.body() == null ? new byte[0] : resp.body();

            if (sc >= 500 && sc < 600) {
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt));
                    continue;
                }
                // Final 5xx — surface as auth error with the raw body preserved as cause context.
                Map<String, Object> raw = parseRaw(respBody);
                Object errObj = raw.get("error");
                String msg = (errObj instanceof String && !((String) errObj).isEmpty())
                        ? (String) errObj
                        : "OAuth token request failed after " + maxAttempts + " attempts: HTTP " + sc;
                throw new QubitonAuthException(sc, msg, raw,
                        new java.io.IOException("HTTP " + sc + " from OAuth token endpoint"));
            }

            if (sc >= 400) {
                Map<String, Object> raw = parseRaw(respBody);
                Object errObj = raw.get("error");
                String msg = (errObj instanceof String && !((String) errObj).isEmpty())
                        ? (String) errObj
                        : "OAuth token request failed: HTTP " + sc;
                throw new QubitonAuthException(sc, msg, raw);
            }

            try {
                JsonNode node = json.readTree(respBody);
                String token = node.path("token").asText(null);
                if (token == null || token.isEmpty()) {
                    throw new QubitonAuthException(sc, "OAuth response missing 'token' field",
                            parseRaw(respBody));
                }
                long ttl = node.path("expiresInSeconds").asLong(3600L);
                if (ttl <= 0L) ttl = 3600L;
                String subName = node.path("subscriptionName").asText(null);
                return new TokenCache(token,
                        System.currentTimeMillis() + ttl * 1000L, subName);
            } catch (QubitonException e) {
                throw e;
            } catch (Exception e) {
                throw new QubitonAuthException(sc,
                        "Failed to parse OAuth response: " + e.getMessage(),
                        Collections.emptyMap(), e);
            }
        }

        throw new QubitonAuthException(0,
                "OAuth token request failed after " + maxAttempts + " attempts: "
                        + (lastFailure == null ? "no response" : lastFailure.getMessage()),
                Collections.emptyMap(), lastFailure);
    }

    /** Same backoff curve as the main client: exponential base * 2^attempt with ±25% jitter. */
    private Duration backoff(int attempt) {
        long baseMillis = 1000L * (1L << Math.min(attempt, 6));
        double jitter = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5;
        long delay = (long) (baseMillis * (1.0 + jitter));
        long cap = maxBackoff == null ? DEFAULT_MAX_BACKOFF.toMillis() : maxBackoff.toMillis();
        if (delay > cap) delay = cap;
        if (delay < 0) delay = 0;
        return Duration.ofMillis(delay);
    }

    private static void sleep(Duration d) {
        if (d == null || d.isZero() || d.isNegative()) return;
        try {
            TimeUnit.MILLISECONDS.sleep(d.toMillis());
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Best-effort parse of an error body into a {@code Map<String,Object>}. The token endpoint
     * normally returns a JSON object; if the server (or an intermediate proxy) returns a JSON
     * array, plain text, or HTML, this returns an empty map and the caller falls back to the
     * sentinel "OAuth token request failed: HTTP {sc}" message.
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> parseRaw(byte[] body) {
        if (body == null || body.length == 0) return Collections.emptyMap();
        try {
            Object parsed = json.readValue(body, Object.class);
            if (parsed instanceof Map) {
                return (Map<String, Object>) parsed;
            }
            // Array / scalar / null body — return empty so caller falls back to default msg.
            return Collections.emptyMap();
        } catch (Exception e) {
            return Collections.emptyMap();
        }
    }

    private static String defaultUserAgent() {
        String javaVer = System.getProperty("java.version", "unknown");
        String osName = System.getProperty("os.name", "unknown");
        String osVer = System.getProperty("os.version", "");
        String os = osVer.isEmpty() ? osName : osName + " " + osVer;
        return "qubiton-java-sdk/oauth (Java/" + javaVer + "; " + os + ")";
    }

    /** Immutable token cache snapshot. */
    private static final class TokenCache {
        final String token;
        final long expiresAtMillis;
        final String subscriptionName;

        TokenCache(String token, long expiresAtMillis, String subscriptionName) {
            this.token = token;
            this.expiresAtMillis = expiresAtMillis;
            this.subscriptionName = subscriptionName;
        }
    }
}
