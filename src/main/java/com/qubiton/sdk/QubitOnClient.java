package com.qubiton.sdk;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qubiton.sdk.auth.OAuth2TokenManager;
import com.qubiton.sdk.exceptions.QubitonAuthException;
import com.qubiton.sdk.exceptions.QubitonException;
import com.qubiton.sdk.exceptions.QubitonNotFoundException;
import com.qubiton.sdk.exceptions.QubitonRateLimitException;
import com.qubiton.sdk.exceptions.QubitonServerException;
import com.qubiton.sdk.exceptions.QubitonValidationException;
import com.qubiton.sdk.models.Address;
import com.qubiton.sdk.models.Ariba;
import com.qubiton.sdk.models.Bank;
import com.qubiton.sdk.models.Bulk;
import com.qubiton.sdk.models.BusinessClassification;
import com.qubiton.sdk.models.BusinessRegistration;
import com.qubiton.sdk.models.Certification;
import com.qubiton.sdk.models.Directors;
import com.qubiton.sdk.models.Dot;
import com.qubiton.sdk.models.Duns;
import com.qubiton.sdk.models.Email;
import com.qubiton.sdk.models.Epa;
import com.qubiton.sdk.models.Esg;
import com.qubiton.sdk.models.ExchangeRates;
import com.qubiton.sdk.models.Gender;
import com.qubiton.sdk.models.Healthcare;
import com.qubiton.sdk.models.Hierarchy;
import com.qubiton.sdk.models.IndiaIdentity;
import com.qubiton.sdk.models.Medpass;
import com.qubiton.sdk.models.Npi;
import com.qubiton.sdk.models.Ownership;
import com.qubiton.sdk.models.PaymentTerms;
import com.qubiton.sdk.models.Pep;
import com.qubiton.sdk.models.Peppol;
import com.qubiton.sdk.models.Phone;
import com.qubiton.sdk.models.Risk;
import com.qubiton.sdk.models.Sanctions;
import com.qubiton.sdk.models.Security;
import com.qubiton.sdk.models.Tax;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/**
 * Default implementation of {@link QubitOnApi}.
 *
 * <p>Construct via {@link #builder()}. Both API key auth (via the lowercase {@code apikey}
 * header) and OAuth2 token-exchange auth (via {@link OAuth2TokenManager}) are supported.
 *
 * <p>The client is safe for concurrent use across multiple threads — the underlying
 * {@link HttpClient} and {@link ObjectMapper} are thread-safe.
 */
public final class QubitOnClient implements QubitOnApi, Closeable {
    /** SDK version surfaced in the User-Agent header. Loaded at class init from version.properties. */
    static final String SDK_VERSION = readSdkVersion();
    /** Default maximum number of attempts (1 initial + retries). Overridable via builder. */
    static final int DEFAULT_MAX_ATTEMPTS = 3;
    /** Default hard cap on backoff between retries. Overridable via builder. */
    static final Duration DEFAULT_MAX_BACKOFF = Duration.ofSeconds(30);

    /** Shared scheduler for non-blocking async retry delays. */
    private static final ScheduledExecutorService RETRY_SCHEDULER = Executors.newScheduledThreadPool(
            Math.max(2, Runtime.getRuntime().availableProcessors() / 2),
            new ThreadFactory() {
                private final AtomicInteger n = new AtomicInteger(0);
                @Override public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "qubiton-retry-" + n.incrementAndGet());
                    t.setDaemon(true);
                    return t;
                }
            });

    /**
     * Shuts down the shared retry scheduler. Call this when shutting down an app server
     * (e.g. Tomcat undeploy, Spring context close) to allow the JVM to exit cleanly when
     * daemon threads are not auto-collected. Once shut down, the scheduler cannot be restarted —
     * any subsequent {@link QubitOnClient} async retry attempts will fail.
     *
     * <p>Idempotent: calling more than once is a no-op.
     */
    public static void shutdownSharedScheduler() {
        if (RETRY_SCHEDULER.isShutdown()) return;
        RETRY_SCHEDULER.shutdown();
        try {
            if (!RETRY_SCHEDULER.awaitTermination(5, TimeUnit.SECONDS)) {
                RETRY_SCHEDULER.shutdownNow();
            }
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            RETRY_SCHEDULER.shutdownNow();
        }
    }

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String apiKey;
    private final OAuth2TokenManager tokenManager;
    private final String baseUrl;
    private final Duration requestTimeout;
    private final String userAgent;
    private final int maxAttempts;
    private final Duration maxBackoff;

    QubitOnClient(QubitOnClientBuilder builder) {
        this.httpClient = builder.httpClient();
        this.objectMapper = builder.objectMapper();
        this.apiKey = builder.apiKey();
        this.userAgent = buildUserAgent();
        // Pass the user-agent into the token manager so its outbound requests share branding.
        this.tokenManager = builder.tokenManager(this.httpClient, this.objectMapper, this.userAgent);
        this.baseUrl = builder.baseUrlNormalized();
        this.requestTimeout = builder.requestTimeoutOrDefault();
        this.maxAttempts = builder.maxAttemptsOrDefault();
        this.maxBackoff = builder.maxBackoffOrDefault();
    }

    /** @return a fresh {@link QubitOnClientBuilder} */
    public static QubitOnClientBuilder builder() {
        return new QubitOnClientBuilder();
    }

    /** @return underlying HTTP client (for advanced introspection) */
    public HttpClient getHttpClient() { return httpClient; }
    /** @return base URL the client is configured against */
    public String getBaseUrl() { return baseUrl; }
    /** @return shared object mapper used for serialisation */
    public ObjectMapper getObjectMapper() { return objectMapper; }

    /**
     * Releases resources owned by the client. Drops the OAuth token from memory.
     *
     * <p>The underlying {@link HttpClient} is intentionally <strong>not</strong> shut down here —
     * Java 11-20's {@code HttpClient} has no shutdown API, and on Java 21+ where
     * {@code HttpClient.close()} exists, callers may share a single client across multiple
     * {@code QubitOnClient} instances (or with their own code) and should manage its lifecycle
     * directly. For app-server cleanup, also call {@link #shutdownSharedScheduler()} once at
     * shutdown.
     */
    @Override public void close() {
        // OAuth2TokenManager has no persistent state to close beyond its in-memory cache;
        // invalidate the token to drop credentials from memory.
        if (tokenManager != null) tokenManager.invalidate();
        // Java 21+: HttpClient implements AutoCloseable. We don't auto-close it here to avoid
        // surprising callers that pass in a shared HttpClient, but applications that own the
        // client can close it themselves after calling QubitOnClient.close().
    }

    // ── HTTP ──────────────────────────────────────────────────────────────

    /**
     * Executes a synchronous request, returning the deserialised response body.
     */
    <T> T executeSync(String method, String path, Object body, Class<T> responseType) {
        return executeSync(method, path, body, json -> readValue(json, responseType));
    }

    <T> T executeSync(String method, String path, Object body, TypeReference<T> ref) {
        return executeSync(method, path, body, json -> readValue(json, ref));
    }

    private <T> T executeSync(String method, String path, Object body, Function<byte[], T> decoder) {
        byte[] bodyBytes = serializeBody(body);
        URI uri = URI.create(baseUrl + path);
        boolean authRetried = false;

        Throwable lastFailure = null;
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            // Capture the token observed at request-build time so a 401 only invalidates that
            // specific token (avoids clobbering a fresh token another thread just installed).
            String observedToken = tokenManager != null ? tokenManager.getToken() : null;
            HttpRequest req = newRequest(method, uri, bodyBytes, observedToken);
            HttpResponse<byte[]> resp;
            try {
                resp = httpClient.send(req, HttpResponse.BodyHandlers.ofByteArray());
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                throw new QubitonException(0, "request interrupted", ie);
            } catch (java.net.http.HttpTimeoutException te) {
                lastFailure = te;
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt, 0, maxBackoff));
                    continue;
                }
                throw new QubitonException(0, "request timed out — please try again", te);
            } catch (IOException io) {
                lastFailure = io;
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt, 0, maxBackoff));
                    continue;
                }
                throw new QubitonException(0, "transport error: " + io.getClass().getSimpleName() + ": " + io.getMessage(), io);
            }

            int status = resp.statusCode();
            byte[] respBody = resp.body() == null ? new byte[0] : resp.body();

            // 401 with OAuth: invalidate cached token and retry once. Doesn't consume an attempt.
            // Use invalidateIfTokenMatches so we only drop the specific token we sent — avoids
            // clobbering a fresher token that another thread may have just installed.
            if (status == 401 && tokenManager != null && !authRetried) {
                tokenManager.invalidateIfTokenMatches(observedToken);
                authRetried = true;
                attempt--; // retry under the same attempt index
                continue;
            }

            // 401 permanent (no OAuth manager, or already retried): surface as auth error,
            // not "request failed after retries".
            if (status == 401) {
                throw buildHttpError(status, respBody);
            }

            // 429 rate limit
            if (status == 429) {
                double retryAfter = parseRetryAfter(headerValue(resp, "Retry-After"));
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt, retryAfter, maxBackoff));
                    continue;
                }
                Map<String, Object> raw = parseRawError(respBody);
                throw new QubitonRateLimitException(retryAfter, raw);
            }

            // 5xx retryable — except 501 Not Implemented (permanent, retrying won't help).
            if (status >= 500 && status < 600 && status != 501) {
                double retryAfter = parseRetryAfter(headerValue(resp, "Retry-After"));
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt, retryAfter, maxBackoff));
                    continue;
                }
                throw buildHttpError(status, respBody);
            }

            // 501 is not retried — treated as a terminal server error.
            if (status == 501) {
                throw buildHttpError(status, respBody);
            }

            // 408 retryable
            if (status == 408) {
                if (attempt < maxAttempts - 1) {
                    sleep(backoff(attempt, 0, maxBackoff));
                    continue;
                }
                throw buildHttpError(status, respBody);
            }

            // Other 4xx: terminal
            if (status >= 400) {
                throw buildHttpError(status, respBody);
            }

            // 2xx
            if (respBody.length == 0) {
                return decoder.apply(null);
            }
            return decoder.apply(respBody);
        }

        if (lastFailure != null) {
            throw new QubitonException(0, "request failed after retries: " + lastFailure.getMessage(), lastFailure);
        }
        throw new QubitonException(0, "request failed after retries");
    }

    /**
     * Async wrapper. Uses {@link HttpClient#sendAsync} so cancellation propagates to the
     * underlying request and no pool worker is blocked while waiting on the network.
     * Retry delays use a shared scheduler ({@link #RETRY_SCHEDULER}) and never call
     * {@code Thread.sleep} on a CompletableFuture pool worker.
     */
    <T> CompletableFuture<T> executeAsync(String method, String path, Object body, Class<T> responseType) {
        return executeAsync(method, path, body, bytes -> readValue(bytes, responseType));
    }

    <T> CompletableFuture<T> executeAsync(String method, String path, Object body, TypeReference<T> ref) {
        return executeAsync(method, path, body, bytes -> readValue(bytes, ref));
    }

    private <T> CompletableFuture<T> executeAsync(String method, String path, Object body, Function<byte[], T> decoder) {
        final byte[] bodyBytes;
        try {
            bodyBytes = serializeBody(body);
        } catch (QubitonException e) {
            CompletableFuture<T> failed = new CompletableFuture<>();
            failed.completeExceptionally(e);
            return failed;
        }
        URI uri = URI.create(baseUrl + path);
        // Outer future wraps the chain so we can propagate cancel() to in-flight HTTP and
        // scheduled retries.
        CompletableFuture<T> outer = new CompletableFuture<>();
        AsyncCancelHandle cancel = new AsyncCancelHandle();
        outer.whenComplete((v, t) -> {
            if (outer.isCancelled()) cancel.cancel();
        });
        attemptAsync(method, uri, bodyBytes, decoder, /*attempt*/ 0, /*authRetried*/ false, cancel)
                .whenComplete((v, t) -> {
                    if (t != null) outer.completeExceptionally(unwrap(t));
                    else outer.complete(v);
                });
        return outer;
    }

    /**
     * Tracks the in-flight HTTP future and any scheduled retry so cancel() can propagate.
     *
     * <p>{@link #cancelled} is set FIRST so that a thread that just observed a non-cancelled
     * handle and is about to set {@link #currentRequest} / {@link #currentSchedule} sees the
     * cancellation flag on its next read and stops scheduling work. The post-set re-check
     * inside the setters closes the race window where a value is installed concurrently with
     * a cancel() call.
     *
     * <p><strong>Known race:</strong> there is a tiny window between
     * {@link #setCurrentRequest(CompletableFuture)} reading the cancellation flag and the
     * setter completing where a concurrent {@link #cancel()} call may have already returned
     * before observing the just-installed future. The reverse-direction re-check inside the
     * setter (and the cancel() reading {@code currentRequest}/{@code currentSchedule}) is
     * intended to converge the two paths, but a request may briefly run after the outer
     * future is marked cancelled. Callers should treat cancellation as best-effort: the
     * outer {@code CompletableFuture} completes with {@code CancellationException} promptly,
     * but the underlying HTTP request may still complete on the wire.
     */
    private static final class AsyncCancelHandle {
        volatile CompletableFuture<?> currentRequest;
        volatile ScheduledFuture<?> currentSchedule;
        volatile boolean cancelled;

        void setCurrentRequest(CompletableFuture<?> f) {
            currentRequest = f;
            if (cancelled && f != null) f.cancel(true);
        }

        void setCurrentSchedule(ScheduledFuture<?> s) {
            currentSchedule = s;
            if (cancelled && s != null) s.cancel(false);
        }

        void cancel() {
            cancelled = true;
            CompletableFuture<?> r = currentRequest;
            if (r != null) r.cancel(true);
            ScheduledFuture<?> s = currentSchedule;
            if (s != null) s.cancel(false);
        }
    }

    private <T> CompletableFuture<T> attemptAsync(String method, URI uri, byte[] bodyBytes,
                                                  Function<byte[], T> decoder, int attempt,
                                                  boolean authRetried, AsyncCancelHandle cancel) {
        if (cancel != null && cancel.cancelled) {
            return failedFuture(new java.util.concurrent.CancellationException("cancelled"));
        }
        // Capture the token observed when this request is built. On a 401 we use
        // invalidateIfTokenMatches so we only drop this specific token — avoids clobbering
        // a fresher token that another concurrent caller may have just installed.
        final String observedToken = tokenManager != null ? tokenManager.getToken() : null;
        HttpRequest req = newRequest(method, uri, bodyBytes, observedToken);
        CompletableFuture<HttpResponse<byte[]>> sendFuture =
                httpClient.sendAsync(req, HttpResponse.BodyHandlers.ofByteArray());
        if (cancel != null) cancel.setCurrentRequest(sendFuture);
        return sendFuture
                .handle((resp, err) -> new AsyncStep<>(resp, err))
                .thenCompose(step -> {
                    if (step.error != null) {
                        Throwable cause = unwrap(step.error);
                        if (cause instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                            return failedFuture(new QubitonException(0, "request interrupted", cause));
                        }
                        if (cause instanceof java.util.concurrent.CancellationException) {
                            return failedFuture(cause);
                        }
                        if (cause instanceof java.net.http.HttpTimeoutException) {
                            if (attempt < maxAttempts - 1) {
                                return scheduleRetry(method, uri, bodyBytes, decoder,
                                        attempt + 1, authRetried, cancel, backoff(attempt, 0, maxBackoff));
                            }
                            return failedFuture(new QubitonException(0,
                                    "request timed out — please try again", cause));
                        }
                        if (cause instanceof IOException) {
                            if (attempt < maxAttempts - 1) {
                                return scheduleRetry(method, uri, bodyBytes, decoder,
                                        attempt + 1, authRetried, cancel, backoff(attempt, 0, maxBackoff));
                            }
                            return failedFuture(new QubitonException(0,
                                    "transport error: " + cause.getClass().getSimpleName()
                                            + ": " + cause.getMessage(), cause));
                        }
                        return failedFuture(cause instanceof RuntimeException
                                ? (RuntimeException) cause
                                : new QubitonException(0, "unexpected error: " + cause.getMessage(), cause));
                    }

                    HttpResponse<byte[]> resp = step.response;
                    int status = resp.statusCode();
                    byte[] respBody = resp.body() == null ? new byte[0] : resp.body();

                    if (status == 401 && tokenManager != null && !authRetried) {
                        tokenManager.invalidateIfTokenMatches(observedToken);
                        // Retry immediately with a fresh token (counts as same attempt — aligns
                        // with executeSync where the auth retry doesn't consume an attempt).
                        return attemptAsync(method, uri, bodyBytes, decoder, attempt, true, cancel);
                    }

                    // 401 permanent (no OAuth manager, or already retried): surface as auth error.
                    if (status == 401) {
                        return failedFuture(buildHttpError(status, respBody));
                    }

                    if (status == 429) {
                        double retryAfter = parseRetryAfter(headerValue(resp, "Retry-After"));
                        if (attempt < maxAttempts - 1) {
                            return scheduleRetry(method, uri, bodyBytes, decoder,
                                    attempt + 1, authRetried, cancel, backoff(attempt, retryAfter, maxBackoff));
                        }
                        Map<String, Object> raw = parseRawError(respBody);
                        return failedFuture(new QubitonRateLimitException(retryAfter, raw));
                    }

                    if (status >= 500 && status < 600 && status != 501) {
                        double retryAfter = parseRetryAfter(headerValue(resp, "Retry-After"));
                        if (attempt < maxAttempts - 1) {
                            return scheduleRetry(method, uri, bodyBytes, decoder,
                                    attempt + 1, authRetried, cancel, backoff(attempt, retryAfter, maxBackoff));
                        }
                        return failedFuture(buildHttpError(status, respBody));
                    }

                    // 501 is not retried — treated as a terminal server error.
                    if (status == 501) {
                        return failedFuture(buildHttpError(status, respBody));
                    }

                    if (status == 408) {
                        if (attempt < maxAttempts - 1) {
                            return scheduleRetry(method, uri, bodyBytes, decoder,
                                    attempt + 1, authRetried, cancel, backoff(attempt, 0, maxBackoff));
                        }
                        return failedFuture(buildHttpError(status, respBody));
                    }

                    if (status >= 400) {
                        return failedFuture(buildHttpError(status, respBody));
                    }

                    // 2xx
                    try {
                        T value = respBody.length == 0 ? decoder.apply(null) : decoder.apply(respBody);
                        return CompletableFuture.completedFuture(value);
                    } catch (RuntimeException re) {
                        return failedFuture(re);
                    }
                });
    }

    private <T> CompletableFuture<T> scheduleRetry(String method, URI uri, byte[] bodyBytes,
                                                   Function<byte[], T> decoder, int nextAttempt,
                                                   boolean authRetried, AsyncCancelHandle cancel,
                                                   Duration delay) {
        CompletableFuture<T> result = new CompletableFuture<>();
        long delayMillis = delay == null || delay.isNegative() ? 0L : delay.toMillis();
        if (delayMillis <= 0L) {
            attemptAsync(method, uri, bodyBytes, decoder, nextAttempt, authRetried, cancel)
                    .whenComplete((v, t) -> {
                        if (t != null) result.completeExceptionally(unwrap(t));
                        else result.complete(v);
                    });
            return result;
        }
        // Schedule THEN install — install through setCurrentSchedule so a concurrent cancel()
        // that already flipped the flag will reach this scheduled future via the re-check
        // inside the setter even if cancel() is called between RETRY_SCHEDULER.schedule and
        // the cancel.setCurrentSchedule call below.
        ScheduledFuture<?> sched = RETRY_SCHEDULER.schedule(() -> {
            if (cancel != null && cancel.cancelled) {
                result.completeExceptionally(new java.util.concurrent.CancellationException("cancelled"));
                return;
            }
            attemptAsync(method, uri, bodyBytes, decoder, nextAttempt, authRetried, cancel)
                    .whenComplete((v, t) -> {
                        if (t != null) result.completeExceptionally(unwrap(t));
                        else result.complete(v);
                    });
        }, delayMillis, TimeUnit.MILLISECONDS);
        if (cancel != null) cancel.setCurrentSchedule(sched);
        return result;
    }

    private static <T> CompletableFuture<T> failedFuture(Throwable t) {
        CompletableFuture<T> f = new CompletableFuture<>();
        f.completeExceptionally(t);
        return f;
    }

    private static Throwable unwrap(Throwable t) {
        while (t instanceof java.util.concurrent.CompletionException && t.getCause() != null) {
            t = t.getCause();
        }
        return t;
    }

    /** Tuple holder for handle() — we can't use Pair without dragging a dep. */
    private static final class AsyncStep<T> {
        final HttpResponse<T> response;
        final Throwable error;
        AsyncStep(HttpResponse<T> response, Throwable error) {
            this.response = response;
            this.error = error;
        }
    }

    private HttpRequest newRequest(String method, URI uri, byte[] bodyBytes) {
        return newRequest(method, uri, bodyBytes,
                tokenManager != null ? tokenManager.getToken() : null);
    }

    /**
     * Variant that uses a previously-observed bearer token instead of asking the token
     * manager for a fresh one. Used by the retry path so {@code invalidateIfTokenMatches}
     * can drop only the specific token we observed — see executeSync/attemptAsync.
     */
    private HttpRequest newRequest(String method, URI uri, byte[] bodyBytes, String bearerToken) {
        HttpRequest.Builder rb = HttpRequest.newBuilder(uri)
                .timeout(requestTimeout)
                .header("Accept", "application/json")
                // Disable transparent gzip to avoid future-server compression breaking decode.
                // Callers supplying their own HttpClient that adds compression should override.
                .header("Accept-Encoding", "identity")
                .header("User-Agent", userAgent);
        if (bodyBytes != null) {
            rb.header("Content-Type", "application/json");
            rb.method(method, HttpRequest.BodyPublishers.ofByteArray(bodyBytes));
        } else {
            rb.method(method, HttpRequest.BodyPublishers.noBody());
        }

        // Auth: prefer Bearer (OAuth) when configured, otherwise lowercase apikey.
        if (tokenManager != null && bearerToken != null && !bearerToken.isEmpty()) {
            rb.header("Authorization", "Bearer " + bearerToken);
        } else if (apiKey != null && !apiKey.isEmpty()) {
            rb.header("apikey", apiKey);
        }

        return rb.build();
    }

    // ── helpers ───────────────────────────────────────────────────────────

    private byte[] serializeBody(Object body) {
        if (body == null) return null;
        // Auto-populate requestedByClient from User-Agent when the request extends BaseRequest
        // and the field is unset. The server enforces [Required] on RequestedByClient — without
        // this, every authenticated request that goes through ASP.NET model validation may 400.
        if (body instanceof com.qubiton.sdk.models.BaseRequest) {
            com.qubiton.sdk.models.BaseRequest br = (com.qubiton.sdk.models.BaseRequest) body;
            if (br.getRequestedByClient() == null || br.getRequestedByClient().isEmpty()) {
                br.setRequestedByClient(userAgent);
            }
        }
        try {
            return objectMapper.writeValueAsBytes(body);
        } catch (JsonProcessingException e) {
            throw new QubitonException(0, "failed to serialise request body: " + e.getMessage(), e);
        }
    }

    private <T> T readValue(byte[] data, Class<T> type) {
        if (data == null || data.length == 0) return null;
        try {
            return objectMapper.readValue(data, type);
        } catch (Exception e) {
            throw new QubitonException(0, "failed to decode response: " + e.getMessage(), e);
        }
    }

    private <T> T readValue(byte[] data, TypeReference<T> ref) {
        if (data == null || data.length == 0) return null;
        try {
            return objectMapper.readValue(data, ref);
        } catch (Exception e) {
            throw new QubitonException(0, "failed to decode response: " + e.getMessage(), e);
        }
    }

    private String headerValue(HttpResponse<?> resp, String name) {
        return resp.headers().firstValue(name).orElse(null);
    }

    private QubitonException buildHttpError(int status, byte[] body) {
        Map<String, Object> raw = parseRawError(body);
        String message = extractErrorMessage(raw);
        if (message == null || message.isEmpty()) {
            String fallback = body == null || body.length == 0
                    ? ("HTTP " + status)
                    : new String(body, StandardCharsets.UTF_8);
            if (fallback.length() > 256) fallback = fallback.substring(0, 256);
            // Strip control chars from the fallback body — protects against log injection
            // when the server returns a non-JSON HTML/XML body containing CR/LF or NULs.
            message = stripControlChars(fallback).trim();
        }
        switch (status) {
            case 401:
            case 403:
                return new QubitonAuthException(status, message, raw);
            case 404:
                return new QubitonNotFoundException(message, raw);
            case 408:
                // 408 Request Timeout is a transport-level condition, not a validation failure.
                // Surface as a generic QubitonException (statusCode preserved for inspection).
                return new QubitonException(status, message, raw);
            default:
                if (status >= 500) {
                    return new QubitonServerException(status, message, raw);
                }
                return new QubitonValidationException(status, message, raw);
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> parseRawError(byte[] body) {
        if (body == null || body.length == 0) return Collections.emptyMap();
        try {
            JsonNode node = objectMapper.readTree(body);
            if (node == null || !node.isObject()) return Collections.emptyMap();
            return objectMapper.convertValue(node, Map.class);
        } catch (Exception e) {
            return Collections.emptyMap();
        }
    }

    private static String extractErrorMessage(Map<String, Object> raw) {
        if (raw == null) return null;
        Object err = raw.get("error");
        if (err instanceof String && !((String) err).isEmpty()) return (String) err;
        Object msg = raw.get("message");
        if (msg instanceof String && !((String) msg).isEmpty()) return (String) msg;
        Object errResp = raw.get("errorResponse");
        if (errResp instanceof Map) {
            Object inner = ((Map<?, ?>) errResp).get("message");
            if (inner instanceof String && !((String) inner).isEmpty()) return (String) inner;
        }
        Object detail = raw.get("detail");
        if (detail instanceof String && !((String) detail).isEmpty()) return (String) detail;
        Object title = raw.get("title");
        if (title instanceof String && !((String) title).isEmpty()) return (String) title;
        return null;
    }

    /**
     * Parses an HTTP {@code Retry-After} header value. Supports both delta-seconds and
     * RFC 1123 HTTP-date forms. Returns 0 on parse failure or missing header.
     */
    static double parseRetryAfter(String header) {
        if (header == null) return 0;
        String h = header.trim();
        if (h.isEmpty()) return 0;
        try {
            double d = Double.parseDouble(h);
            // Reject NaN / Infinity / negatives — clamp to 0 so the caller's backoff floor
            // logic still works.
            if (!Double.isFinite(d) || d < 0) return 0;
            return d;
        } catch (NumberFormatException ignored) { /* fall through to date parse */ }
        try {
            ZonedDateTime when = ZonedDateTime.parse(h, DateTimeFormatter.RFC_1123_DATE_TIME);
            // Compare against UTC "now" — using the parsed value's zone could yield a
            // negative delta when the system clock differs from UTC.
            long deltaMillis = ChronoUnit.MILLIS.between(ZonedDateTime.now(ZoneOffset.UTC), when);
            if (deltaMillis <= 0) return 0;
            return deltaMillis / 1000.0;
        } catch (DateTimeParseException ignored) {
            return 0;
        }
    }

    /**
     * Computes backoff before the next retry attempt: exponential base * 2^attempt with
     * ±25% jitter. Honours a server {@code Retry-After} hint as the floor. Capped at maxBackoff.
     */
    static Duration backoff(int attempt, double retryAfterSeconds, Duration maxBackoff) {
        long baseMillis = 1000L * (1L << Math.min(attempt, 6)); // 1s, 2s, 4s, ...
        if (retryAfterSeconds > 0) {
            long hinted = (long) (retryAfterSeconds * 1000L);
            if (hinted > baseMillis) baseMillis = hinted;
        }
        double jitter = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5; // ±25%
        long delay = (long) (baseMillis * (1.0 + jitter));
        long cap = maxBackoff == null ? DEFAULT_MAX_BACKOFF.toMillis() : maxBackoff.toMillis();
        if (delay > cap) delay = cap;
        if (delay < 0) delay = 0;
        return Duration.ofMillis(delay);
    }

    /** Legacy 2-arg backoff used in tests. Kept package-private. */
    static Duration backoff(int attempt, double retryAfterSeconds) {
        return backoff(attempt, retryAfterSeconds, DEFAULT_MAX_BACKOFF);
    }

    private static void sleep(Duration d) {
        if (d == null || d.isZero() || d.isNegative()) return;
        try {
            TimeUnit.MILLISECONDS.sleep(d.toMillis());
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    private static String buildUserAgent() {
        String javaVer = stripControlChars(System.getProperty("java.version", "unknown"));
        String osName = stripControlChars(System.getProperty("os.name", "unknown"));
        String osVer = stripControlChars(System.getProperty("os.version", ""));
        String os = osVer.isEmpty() ? osName : osName + " " + osVer;
        String version = stripControlChars(SDK_VERSION);
        return "qubiton-java-sdk/" + version + " (Java/" + javaVer + "; " + os + ")";
    }

    /**
     * Strips ASCII control characters (0x00-0x1F, 0x7F) and CR/LF from a header-bound string.
     * Avoids HTTP response splitting / log injection from anomalous system properties.
     */
    private static String stripControlChars(String s) {
        if (s == null || s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x20 && c != 0x7F) sb.append(c);
        }
        return sb.toString();
    }

    /**
     * Reads the SDK version from a build-time {@code version.properties} resource (filtered by
     * Maven), falling back to the JAR manifest's {@code Implementation-Version}, and finally
     * to a hardcoded sentinel when running unpackaged (e.g. from an IDE).
     */
    private static String readSdkVersion() {
        // 1. Filtered properties resource (preferred — survives shading and reflection-stripped builds).
        try (InputStream in = QubitOnClient.class.getResourceAsStream("/qubiton-sdk-version.properties")) {
            if (in != null) {
                Properties p = new Properties();
                p.load(in);
                String v = p.getProperty("version");
                if (v != null && !v.isEmpty() && !v.startsWith("@")) return v;
            }
        } catch (IOException ignored) { /* fall through */ }
        // 2. JAR manifest.
        try {
            Package pkg = QubitOnClient.class.getPackage();
            if (pkg != null) {
                String v = pkg.getImplementationVersion();
                if (v != null && !v.isEmpty()) return v;
            }
        } catch (Exception ignored) { /* fall through */ }
        return "qubiton-sdk-dev";
    }

    // ── API methods ───────────────────────────────────────────────────────

    @Override public Address.AddressResponse validateAddress(Address.AddressRequest r) {
        return executeSync("POST", "/api/address/validate", r, Address.AddressResponse.class);
    }
    @Override public CompletableFuture<Address.AddressResponse> validateAddressAsync(Address.AddressRequest r) {
        return executeAsync("POST", "/api/address/validate", r, Address.AddressResponse.class);
    }

    private static String requireCountryIso2(Tax.TaxRequest r) {
        String c = r == null ? null : r.getCountry();
        if (c == null || c.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "TaxRequest.country is required — must be a 2-letter ISO country code");
        }
        return c.trim().toLowerCase(java.util.Locale.ROOT);
    }

    @Override public Tax.TaxResponse validateTax(Tax.TaxRequest r) {
        String iso = requireCountryIso2(r);
        return executeSync("POST", "/api/" + iso + "tax/validate", r, Tax.TaxResponse.class);
    }
    @Override public CompletableFuture<Tax.TaxResponse> validateTaxAsync(Tax.TaxRequest r) {
        String iso;
        try { iso = requireCountryIso2(r); }
        catch (IllegalArgumentException ie) {
            CompletableFuture<Tax.TaxResponse> f = new CompletableFuture<>();
            f.completeExceptionally(ie);
            return f;
        }
        return executeAsync("POST", "/api/" + iso + "tax/validate", r, Tax.TaxResponse.class);
    }

    @Override public Tax.TaxFormatResponse validateTaxFormat(Tax.TaxFormatRequest r) {
        return executeSync("POST", "/api/tax/format-validate", r, Tax.TaxFormatResponse.class);
    }
    @Override public CompletableFuture<Tax.TaxFormatResponse> validateTaxFormatAsync(Tax.TaxFormatRequest r) {
        return executeAsync("POST", "/api/tax/format-validate", r, Tax.TaxFormatResponse.class);
    }

    private static final TypeReference<List<Tax.TaxFormatCountry>> TAX_FORMAT_COUNTRY_LIST =
            new TypeReference<List<Tax.TaxFormatCountry>>() {};

    @Override public List<Tax.TaxFormatCountry> getSupportedTaxFormats() {
        return executeSync("GET", "/api/tax/format-validate/countries", null, TAX_FORMAT_COUNTRY_LIST);
    }
    @Override public CompletableFuture<List<Tax.TaxFormatCountry>> getSupportedTaxFormatsAsync() {
        return executeAsync("GET", "/api/tax/format-validate/countries", null, TAX_FORMAT_COUNTRY_LIST);
    }

    @Override public Bank.BankResponse validateBankAccount(Bank.BankRequest r) {
        return executeSync("POST", "/api/bank/validate", r, Bank.BankResponse.class);
    }
    @Override public CompletableFuture<Bank.BankResponse> validateBankAccountAsync(Bank.BankRequest r) {
        return executeAsync("POST", "/api/bank/validate", r, Bank.BankResponse.class);
    }

    @Override public Bank.BankAccountProResponse validateBankPro(Bank.BankAccountProRequest r) {
        return executeSync("POST", "/api/bankaccount/pro/validate", r, Bank.BankAccountProResponse.class);
    }
    @Override public CompletableFuture<Bank.BankAccountProResponse> validateBankProAsync(Bank.BankAccountProRequest r) {
        return executeAsync("POST", "/api/bankaccount/pro/validate", r, Bank.BankAccountProResponse.class);
    }

    @Override public Email.EmailResponse validateEmail(Email.EmailRequest r) {
        return executeSync("POST", "/api/email/validate", r, Email.EmailResponse.class);
    }
    @Override public CompletableFuture<Email.EmailResponse> validateEmailAsync(Email.EmailRequest r) {
        return executeAsync("POST", "/api/email/validate", r, Email.EmailResponse.class);
    }

    @Override public Phone.PhoneResponse validatePhone(Phone.PhoneRequest r) {
        return executeSync("POST", "/api/phone/validate", r, Phone.PhoneResponse.class);
    }
    @Override public CompletableFuture<Phone.PhoneResponse> validatePhoneAsync(Phone.PhoneRequest r) {
        return executeAsync("POST", "/api/phone/validate", r, Phone.PhoneResponse.class);
    }

    @Override public BusinessRegistration.BusinessRegistrationResponse lookupBusinessRegistration(
            BusinessRegistration.BusinessRegistrationRequest r) {
        return executeSync("POST", "/api/businessregistration/lookup", r,
                BusinessRegistration.BusinessRegistrationResponse.class);
    }
    @Override public CompletableFuture<BusinessRegistration.BusinessRegistrationResponse> lookupBusinessRegistrationAsync(
            BusinessRegistration.BusinessRegistrationRequest r) {
        return executeAsync("POST", "/api/businessregistration/lookup", r,
                BusinessRegistration.BusinessRegistrationResponse.class);
    }

    @Override public Peppol.PeppolResponse validatePeppol(Peppol.PeppolRequest r) {
        return executeSync("POST", "/api/peppol/validate", r, Peppol.PeppolResponse.class);
    }
    @Override public CompletableFuture<Peppol.PeppolResponse> validatePeppolAsync(Peppol.PeppolRequest r) {
        return executeAsync("POST", "/api/peppol/validate", r, Peppol.PeppolResponse.class);
    }

    private static final TypeReference<List<Peppol.PeppolScheme>> PEPPOL_SCHEME_LIST =
            new TypeReference<List<Peppol.PeppolScheme>>() {};

    @Override public List<Peppol.PeppolScheme> getPeppolSchemes() {
        return executeSync("GET", "/api/peppol/schemes", null, PEPPOL_SCHEME_LIST);
    }
    @Override public CompletableFuture<List<Peppol.PeppolScheme>> getPeppolSchemesAsync() {
        return executeAsync("GET", "/api/peppol/schemes", null, PEPPOL_SCHEME_LIST);
    }

    @Override public Sanctions.SanctionsResponse checkSanctions(Sanctions.SanctionsRequest r) {
        return executeSync("POST", "/api/prohibited/lookup", r, Sanctions.SanctionsResponse.class);
    }
    @Override public CompletableFuture<Sanctions.SanctionsResponse> checkSanctionsAsync(Sanctions.SanctionsRequest r) {
        return executeAsync("POST", "/api/prohibited/lookup", r, Sanctions.SanctionsResponse.class);
    }

    @Override public Pep.PEPResponse screenPEP(Pep.PEPRequest r) {
        return executeSync("POST", "/api/pep/lookup", r, Pep.PEPResponse.class);
    }
    @Override public CompletableFuture<Pep.PEPResponse> screenPEPAsync(Pep.PEPRequest r) {
        return executeAsync("POST", "/api/pep/lookup", r, Pep.PEPResponse.class);
    }

    @Override public Directors.DirectorsResponse checkDirectors(Directors.DirectorsRequest r) {
        return executeSync("POST", "/api/disqualifieddirectors/validate", r, Directors.DirectorsResponse.class);
    }
    @Override public CompletableFuture<Directors.DirectorsResponse> checkDirectorsAsync(Directors.DirectorsRequest r) {
        return executeAsync("POST", "/api/disqualifieddirectors/validate", r, Directors.DirectorsResponse.class);
    }

    private static final TypeReference<List<Epa.EPAResponse>> EPA_LIST =
            new TypeReference<List<Epa.EPAResponse>>() {};

    @Override public List<Epa.EPAResponse> checkEPAProsecution(Epa.EPARequest r) {
        return executeSync("POST", "/api/criminalprosecution/validate", r, EPA_LIST);
    }
    @Override public CompletableFuture<List<Epa.EPAResponse>> checkEPAProsecutionAsync(Epa.EPARequest r) {
        return executeAsync("POST", "/api/criminalprosecution/validate", r, EPA_LIST);
    }

    @Override public List<Epa.EPAResponse> lookupEPAProsecution(Epa.EPARequest r) {
        return executeSync("POST", "/api/criminalprosecution/lookup", r, EPA_LIST);
    }
    @Override public CompletableFuture<List<Epa.EPAResponse>> lookupEPAProsecutionAsync(Epa.EPARequest r) {
        return executeAsync("POST", "/api/criminalprosecution/lookup", r, EPA_LIST);
    }

    @Override public Healthcare.HealthcareExclusionResponse checkHealthcareExclusion(Healthcare.HealthcareExclusionRequest r) {
        return executeSync("POST", "/api/providerexclusion/validate", r, Healthcare.HealthcareExclusionResponse.class);
    }
    @Override public CompletableFuture<Healthcare.HealthcareExclusionResponse> checkHealthcareExclusionAsync(
            Healthcare.HealthcareExclusionRequest r) {
        return executeAsync("POST", "/api/providerexclusion/validate", r, Healthcare.HealthcareExclusionResponse.class);
    }

    @Override public Healthcare.HealthcareExclusionResponse lookupHealthcareExclusion(Healthcare.HealthcareExclusionRequest r) {
        return executeSync("POST", "/api/providerexclusion/lookup", r, Healthcare.HealthcareExclusionResponse.class);
    }
    @Override public CompletableFuture<Healthcare.HealthcareExclusionResponse> lookupHealthcareExclusionAsync(
            Healthcare.HealthcareExclusionRequest r) {
        return executeAsync("POST", "/api/providerexclusion/lookup", r, Healthcare.HealthcareExclusionResponse.class);
    }

    @Override public Healthcare.HealthcareLookupResponse lookupHealthcare(Healthcare.HealthcareLookupRequest r) {
        return executeSync("POST", "/api/healthcare/lookup", r, Healthcare.HealthcareLookupResponse.class);
    }
    @Override public CompletableFuture<Healthcare.HealthcareLookupResponse> lookupHealthcareAsync(
            Healthcare.HealthcareLookupRequest r) {
        return executeAsync("POST", "/api/healthcare/lookup", r, Healthcare.HealthcareLookupResponse.class);
    }

    // /api/risk/lookup only accepts the ESG categories (Social, Governance, Environmental).
    // Bankruptcy / Credit Score / Fail Rate route through /api/risk/riskcontrol which returns
    // a single RiskControlResponse object (NOT a list).
    @Override public Risk.BankruptcyResponse checkBankruptcyRisk(Risk.BankruptcyRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Bankruptcy", r.getCountry());
        return executeSync("POST", "/api/risk/riskcontrol", body, Risk.BankruptcyResponse.class);
    }
    @Override public CompletableFuture<Risk.BankruptcyResponse> checkBankruptcyRiskAsync(Risk.BankruptcyRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Bankruptcy", r.getCountry());
        return executeAsync("POST", "/api/risk/riskcontrol", body, Risk.BankruptcyResponse.class);
    }

    @Override public Risk.CreditScoreResponse lookupCreditScore(Risk.CreditScoreRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Credit Score", r.getCountry());
        return executeSync("POST", "/api/risk/riskcontrol", body, Risk.CreditScoreResponse.class);
    }
    @Override public CompletableFuture<Risk.CreditScoreResponse> lookupCreditScoreAsync(Risk.CreditScoreRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Credit Score", r.getCountry());
        return executeAsync("POST", "/api/risk/riskcontrol", body, Risk.CreditScoreResponse.class);
    }

    @Override public Risk.FailRateResponse lookupFailRate(Risk.FailRateRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Fail Rate", r.getCountry());
        return executeSync("POST", "/api/risk/riskcontrol", body, Risk.FailRateResponse.class);
    }
    @Override public CompletableFuture<Risk.FailRateResponse> lookupFailRateAsync(Risk.FailRateRequest r) {
        Risk.RiskLookupRequest body = new Risk.RiskLookupRequest(r.getCompanyName(), "Fail Rate", r.getCountry());
        return executeAsync("POST", "/api/risk/riskcontrol", body, Risk.FailRateResponse.class);
    }

    @Override public <T> T riskLookup(Risk.RiskLookupRequest body, Class<T> responseType) {
        return executeSync("POST", "/api/risk/lookup", body, responseType);
    }
    @Override public <T> CompletableFuture<T> riskLookupAsync(Risk.RiskLookupRequest body, Class<T> responseType) {
        return executeAsync("POST", "/api/risk/lookup", body, responseType);
    }

    @Override public Risk.EntityRiskResponse assessEntityRisk(Risk.EntityRiskRequest r) {
        return executeSync("POST", "/api/entity/fraud/lookup", r, Risk.EntityRiskResponse.class);
    }
    @Override public CompletableFuture<Risk.EntityRiskResponse> assessEntityRiskAsync(Risk.EntityRiskRequest r) {
        return executeAsync("POST", "/api/entity/fraud/lookup", r, Risk.EntityRiskResponse.class);
    }

    private static final TypeReference<List<Risk.CreditAnalysisResponse>> CREDIT_ANALYSIS_LIST =
            new TypeReference<List<Risk.CreditAnalysisResponse>>() {};

    @Override public List<Risk.CreditAnalysisResponse> lookupCreditAnalysis(Risk.CreditAnalysisRequest r) {
        return executeSync("POST", "/api/creditanalysis/lookup", r, CREDIT_ANALYSIS_LIST);
    }
    @Override public CompletableFuture<List<Risk.CreditAnalysisResponse>> lookupCreditAnalysisAsync(Risk.CreditAnalysisRequest r) {
        return executeAsync("POST", "/api/creditanalysis/lookup", r, CREDIT_ANALYSIS_LIST);
    }

    @Override public Esg.ESGResponse lookupESGScore(Esg.ESGRequest r) {
        return executeSync("POST", esgPath(r), r, Esg.ESGResponse.class);
    }
    @Override public CompletableFuture<Esg.ESGResponse> lookupESGScoreAsync(Esg.ESGRequest r) {
        return executeAsync("POST", esgPath(r), r, Esg.ESGResponse.class);
    }

    /**
     * Build the ESG endpoint path with country and domain as query-string
     * parameters. Server binds them as {@code [FromQuery]} on ESGController,
     * not body — they are {@code @JsonIgnore} on {@link Esg.ESGRequest} so
     * Jackson naturally omits them from the marshalled body.
     */
    private static String esgPath(Esg.ESGRequest r) {
        if (r == null) return "/api/esg/Scores";
        StringBuilder qs = new StringBuilder();
        if (r.getCountry() != null && !r.getCountry().isEmpty()) {
            qs.append("country=").append(java.net.URLEncoder.encode(r.getCountry(), java.nio.charset.StandardCharsets.UTF_8));
        }
        if (r.getDomain() != null && !r.getDomain().isEmpty()) {
            if (qs.length() > 0) qs.append('&');
            qs.append("domain=").append(java.net.URLEncoder.encode(r.getDomain(), java.nio.charset.StandardCharsets.UTF_8));
        }
        return qs.length() == 0 ? "/api/esg/Scores" : "/api/esg/Scores?" + qs;
    }

    @Override public Security.DomainSecurityResponse domainSecurityReport(Security.DomainSecurityRequest r) {
        return executeSync("POST", "/api/itsecurity/domainreport", r, Security.DomainSecurityResponse.class);
    }
    @Override public CompletableFuture<Security.DomainSecurityResponse> domainSecurityReportAsync(Security.DomainSecurityRequest r) {
        return executeAsync("POST", "/api/itsecurity/domainreport", r, Security.DomainSecurityResponse.class);
    }

    @Override public Security.IPQualityResponse checkIPQuality(Security.IPQualityRequest r) {
        return executeSync("POST", "/api/ipquality/validate", r, Security.IPQualityResponse.class);
    }
    @Override public CompletableFuture<Security.IPQualityResponse> checkIPQualityAsync(Security.IPQualityRequest r) {
        return executeAsync("POST", "/api/ipquality/validate", r, Security.IPQualityResponse.class);
    }

    private static final TypeReference<List<Ownership.BeneficialOwnershipResponse>> BENEFICIAL_OWNERSHIP_LIST =
            new TypeReference<List<Ownership.BeneficialOwnershipResponse>>() {};

    @Override public List<Ownership.BeneficialOwnershipResponse> lookupBeneficialOwnership(Ownership.BeneficialOwnershipRequest r) {
        return executeSync("POST", "/api/beneficialownership/lookup", r, BENEFICIAL_OWNERSHIP_LIST);
    }
    @Override public CompletableFuture<List<Ownership.BeneficialOwnershipResponse>> lookupBeneficialOwnershipAsync(
            Ownership.BeneficialOwnershipRequest r) {
        return executeAsync("POST", "/api/beneficialownership/lookup", r, BENEFICIAL_OWNERSHIP_LIST);
    }

    private static final TypeReference<List<Hierarchy.CorporateHierarchyResponse>> CORPORATE_HIERARCHY_LIST =
            new TypeReference<List<Hierarchy.CorporateHierarchyResponse>>() {};

    @Override public List<Hierarchy.CorporateHierarchyResponse> lookupCorporateHierarchy(Hierarchy.CorporateHierarchyRequest r) {
        return executeSync("POST", "/api/corporatehierarchy/lookup", r, CORPORATE_HIERARCHY_LIST);
    }
    @Override public CompletableFuture<List<Hierarchy.CorporateHierarchyResponse>> lookupCorporateHierarchyAsync(
            Hierarchy.CorporateHierarchyRequest r) {
        return executeAsync("POST", "/api/corporatehierarchy/lookup", r, CORPORATE_HIERARCHY_LIST);
    }

    @Override public Duns.DUNSResponse lookupDUNS(Duns.DUNSRequest r) {
        return executeSync("POST", "/api/duns-number-lookup", r, Duns.DUNSResponse.class);
    }
    @Override public CompletableFuture<Duns.DUNSResponse> lookupDUNSAsync(Duns.DUNSRequest r) {
        return executeAsync("POST", "/api/duns-number-lookup", r, Duns.DUNSResponse.class);
    }

    @Override public Hierarchy.HierarchyResponse lookupHierarchy(Hierarchy.HierarchyRequest r) {
        return executeSync("POST", "/api/company/hierarchy/lookup", r, Hierarchy.HierarchyResponse.class);
    }
    @Override public CompletableFuture<Hierarchy.HierarchyResponse> lookupHierarchyAsync(Hierarchy.HierarchyRequest r) {
        return executeAsync("POST", "/api/company/hierarchy/lookup", r, Hierarchy.HierarchyResponse.class);
    }

    @Override public Npi.NPIResponse validateNPI(Npi.NPIRequest r) {
        return executeSync("POST", "/api/nationalprovideridentifier/validate", r, Npi.NPIResponse.class);
    }
    @Override public CompletableFuture<Npi.NPIResponse> validateNPIAsync(Npi.NPIRequest r) {
        return executeAsync("POST", "/api/nationalprovideridentifier/validate", r, Npi.NPIResponse.class);
    }

    @Override public Medpass.MedpassResponse validateMedpass(Medpass.MedpassRequest r) {
        return executeSync("POST", "/api/medpass/validate", r, Medpass.MedpassResponse.class);
    }
    @Override public CompletableFuture<Medpass.MedpassResponse> validateMedpassAsync(Medpass.MedpassRequest r) {
        return executeAsync("POST", "/api/medpass/validate", r, Medpass.MedpassResponse.class);
    }

    private static final TypeReference<List<Dot.DOTCarrierResponse>> DOT_CARRIER_LIST =
            new TypeReference<List<Dot.DOTCarrierResponse>>() {};

    @Override public List<Dot.DOTCarrierResponse> lookupDOTCarrier(Dot.DOTCarrierRequest r) {
        return executeSync("POST", "/api/dot/fmcsa/lookup", r, DOT_CARRIER_LIST);
    }
    @Override public CompletableFuture<List<Dot.DOTCarrierResponse>> lookupDOTCarrierAsync(Dot.DOTCarrierRequest r) {
        return executeAsync("POST", "/api/dot/fmcsa/lookup", r, DOT_CARRIER_LIST);
    }

    @Override public IndiaIdentity.IndiaIdentityResponse validateIndiaIdentity(IndiaIdentity.IndiaIdentityRequest r) {
        return executeSync("POST", "/api/inidentity/validate", r, IndiaIdentity.IndiaIdentityResponse.class);
    }
    @Override public CompletableFuture<IndiaIdentity.IndiaIdentityResponse> validateIndiaIdentityAsync(
            IndiaIdentity.IndiaIdentityRequest r) {
        return executeAsync("POST", "/api/inidentity/validate", r, IndiaIdentity.IndiaIdentityResponse.class);
    }

    @Override public Certification.CertificationResponse validateCertification(Certification.CertificationRequest r) {
        return executeSync("POST", "/api/certification/validate", r, Certification.CertificationResponse.class);
    }
    @Override public CompletableFuture<Certification.CertificationResponse> validateCertificationAsync(
            Certification.CertificationRequest r) {
        return executeAsync("POST", "/api/certification/validate", r, Certification.CertificationResponse.class);
    }

    private static final TypeReference<List<Certification.CertificationResponse>> CERTIFICATION_LIST =
            new TypeReference<List<Certification.CertificationResponse>>() {};

    @Override public List<Certification.CertificationResponse> lookupCertification(Certification.CertificationRequest r) {
        return executeSync("POST", "/api/certification/lookup", r, CERTIFICATION_LIST);
    }
    @Override public CompletableFuture<List<Certification.CertificationResponse>> lookupCertificationAsync(
            Certification.CertificationRequest r) {
        return executeAsync("POST", "/api/certification/lookup", r, CERTIFICATION_LIST);
    }

    @Override public BusinessClassification.BusinessClassificationResponse lookupBusinessClassification(
            BusinessClassification.BusinessClassificationRequest r) {
        return executeSync("POST", "/api/businessclassification/lookup", r,
                BusinessClassification.BusinessClassificationResponse.class);
    }
    @Override public CompletableFuture<BusinessClassification.BusinessClassificationResponse> lookupBusinessClassificationAsync(
            BusinessClassification.BusinessClassificationRequest r) {
        return executeAsync("POST", "/api/businessclassification/lookup", r,
                BusinessClassification.BusinessClassificationResponse.class);
    }

    private static final TypeReference<List<BusinessClassification.IndustryCodeResponse>> INDUSTRY_CODE_LIST =
            new TypeReference<List<BusinessClassification.IndustryCodeResponse>>() {};

    @Override public List<BusinessClassification.IndustryCodeResponse> lookupNaicsByDigits(String digits) {
        validateNaicsDigits(digits);
        return executeSync("GET",
                "/api/businessclassification/naics/" + encodePath(digits), null,
                INDUSTRY_CODE_LIST);
    }
    @Override public CompletableFuture<List<BusinessClassification.IndustryCodeResponse>> lookupNaicsByDigitsAsync(String digits) {
        try {
            validateNaicsDigits(digits);
        } catch (IllegalArgumentException ie) {
            CompletableFuture<List<BusinessClassification.IndustryCodeResponse>> f = new CompletableFuture<>();
            f.completeExceptionally(ie);
            return f;
        }
        return executeAsync("GET",
                "/api/businessclassification/naics/" + encodePath(digits), null,
                INDUSTRY_CODE_LIST);
    }

    private static void validateNaicsDigits(String digits) {
        if (digits == null || !digits.matches("\\d{2,6}")) {
            throw new IllegalArgumentException(
                    "lookupNaicsByDigits: digits must match \\d{2,6}, got: " + digits);
        }
    }

    @Override public List<BusinessClassification.IndustryCodeResponse> lookupSicByDigits(String digits) {
        return executeSync("GET",
                "/api/businessclassification/sic/" + encodePath(digits), null,
                INDUSTRY_CODE_LIST);
    }
    @Override public CompletableFuture<List<BusinessClassification.IndustryCodeResponse>> lookupSicByDigitsAsync(String digits) {
        return executeAsync("GET",
                "/api/businessclassification/sic/" + encodePath(digits), null,
                INDUSTRY_CODE_LIST);
    }

    @Override public PaymentTerms.PaymentTermsResponse analyzePaymentTerms(PaymentTerms.PaymentTermsRequest r) {
        return executeSync("POST", "/api/paymentterms/validate", r, PaymentTerms.PaymentTermsResponse.class);
    }
    @Override public CompletableFuture<PaymentTerms.PaymentTermsResponse> analyzePaymentTermsAsync(
            PaymentTerms.PaymentTermsRequest r) {
        return executeAsync("POST", "/api/paymentterms/validate", r, PaymentTerms.PaymentTermsResponse.class);
    }

    @Override public ExchangeRates.ExchangeRateResponse lookupExchangeRates(ExchangeRates.ExchangeRateRequest r) {
        String base = r == null ? null : r.getBaseCurrency();
        String path = "/api/currency/exchange-rates/" + encodePath(base == null ? "" : base);
        return executeSync("POST", path, r == null ? null : r.getDates(), ExchangeRates.ExchangeRateResponse.class);
    }
    @Override public CompletableFuture<ExchangeRates.ExchangeRateResponse> lookupExchangeRatesAsync(
            ExchangeRates.ExchangeRateRequest r) {
        String base = r == null ? null : r.getBaseCurrency();
        String path = "/api/currency/exchange-rates/" + encodePath(base == null ? "" : base);
        return executeAsync("POST", path, r == null ? null : r.getDates(), ExchangeRates.ExchangeRateResponse.class);
    }

    private static final TypeReference<List<Ariba.AribaSupplierResponse>> ARIBA_SUPPLIER_LIST =
            new TypeReference<List<Ariba.AribaSupplierResponse>>() {};

    @Override public List<Ariba.AribaSupplierResponse> lookupAribaSupplier(Ariba.AribaSupplierRequest r) {
        return executeSync("POST", "/api/aribasupplierprofile/lookup", r, ARIBA_SUPPLIER_LIST);
    }
    @Override public CompletableFuture<List<Ariba.AribaSupplierResponse>> lookupAribaSupplierAsync(Ariba.AribaSupplierRequest r) {
        return executeAsync("POST", "/api/aribasupplierprofile/lookup", r, ARIBA_SUPPLIER_LIST);
    }

    @Override public Ariba.AribaSupplierResponse validateAribaSupplier(Ariba.AribaSupplierRequest r) {
        return executeSync("POST", "/api/aribasupplierprofile/validate", r, Ariba.AribaSupplierResponse.class);
    }
    @Override public CompletableFuture<Ariba.AribaSupplierResponse> validateAribaSupplierAsync(Ariba.AribaSupplierRequest r) {
        return executeAsync("POST", "/api/aribasupplierprofile/validate", r, Ariba.AribaSupplierResponse.class);
    }

    @Override public Gender.GenderResponse identifyGender(Gender.GenderRequest r) {
        return executeSync("POST", "/api/genderize/identifygender", r, Gender.GenderResponse.class);
    }
    @Override public CompletableFuture<Gender.GenderResponse> identifyGenderAsync(Gender.GenderRequest r) {
        return executeAsync("POST", "/api/genderize/identifygender", r, Gender.GenderResponse.class);
    }

    private static final TypeReference<Map<String, Object>> MAP_RESPONSE =
            new TypeReference<Map<String, Object>>() {};

    @Override public Map<String, Object> screenContinuous(Map<String, Object> r) {
        return executeSync("POST", "/api/continuous-screening/screen", r, MAP_RESPONSE);
    }
    @Override public CompletableFuture<Map<String, Object>> screenContinuousAsync(Map<String, Object> r) {
        return executeAsync("POST", "/api/continuous-screening/screen", r, MAP_RESPONSE);
    }

    @Override public Bulk.BulkStatusResponse checkBulkStatus(Bulk.BulkStatusRequest r) {
        return executeSync("POST", "/api/bulkstatus/check", r, Bulk.BulkStatusResponse.class);
    }
    @Override public CompletableFuture<Bulk.BulkStatusResponse> checkBulkStatusAsync(Bulk.BulkStatusRequest r) {
        return executeAsync("POST", "/api/bulkstatus/check", r, Bulk.BulkStatusResponse.class);
    }

    // ── Bulk submit/pickup pairs ──────────────────────────────────────────

    private static final TypeReference<List<Address.AddressResponse>> ADDRESS_RESPONSE_LIST =
            new TypeReference<List<Address.AddressResponse>>() {};
    private static final TypeReference<List<Bank.BankAccountProResponse>> BANK_PRO_RESPONSE_LIST =
            new TypeReference<List<Bank.BankAccountProResponse>>() {};
    private static final TypeReference<List<Tax.TaxResponse>> TAX_RESPONSE_LIST =
            new TypeReference<List<Tax.TaxResponse>>() {};
    private static final TypeReference<List<Map<String, Object>>> MAP_LIST =
            new TypeReference<List<Map<String, Object>>>() {};

    @Override public Bulk.BulkSubmitResponse submitBulkAddressValidate(List<Address.AddressRequest> records) {
        return executeSync("POST", "/api/address/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }
    @Override public CompletableFuture<Bulk.BulkSubmitResponse> submitBulkAddressValidateAsync(List<Address.AddressRequest> records) {
        return executeAsync("POST", "/api/address/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }

    @Override public List<Address.AddressResponse> pickupBulkAddressValidate(Bulk.BulkPickupRequest r) {
        return executeSync("POST", "/api/address/bulk/pickup", r, ADDRESS_RESPONSE_LIST);
    }
    @Override public CompletableFuture<List<Address.AddressResponse>> pickupBulkAddressValidateAsync(Bulk.BulkPickupRequest r) {
        return executeAsync("POST", "/api/address/bulk/pickup", r, ADDRESS_RESPONSE_LIST);
    }

    @Override public Bulk.BulkSubmitResponse submitBulkBankProValidate(List<Bank.BankAccountProRequest> records) {
        return executeSync("POST", "/api/bankaccount/pro/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }
    @Override public CompletableFuture<Bulk.BulkSubmitResponse> submitBulkBankProValidateAsync(List<Bank.BankAccountProRequest> records) {
        return executeAsync("POST", "/api/bankaccount/pro/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }

    @Override public List<Bank.BankAccountProResponse> pickupBulkBankProValidate(Bulk.BulkPickupRequest r) {
        return executeSync("POST", "/api/bankaccount/pro/bulk/pickup", r, BANK_PRO_RESPONSE_LIST);
    }
    @Override public CompletableFuture<List<Bank.BankAccountProResponse>> pickupBulkBankProValidateAsync(Bulk.BulkPickupRequest r) {
        return executeAsync("POST", "/api/bankaccount/pro/bulk/pickup", r, BANK_PRO_RESPONSE_LIST);
    }

    @Override public Bulk.BulkSubmitResponse submitBulkTaxValidate(List<Tax.TaxRequest> records) {
        return executeSync("POST", "/api/tax/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }
    @Override public CompletableFuture<Bulk.BulkSubmitResponse> submitBulkTaxValidateAsync(List<Tax.TaxRequest> records) {
        return executeAsync("POST", "/api/tax/bulk/validate", records, Bulk.BulkSubmitResponse.class);
    }

    @Override public List<Tax.TaxResponse> pickupBulkTaxValidate(Bulk.BulkPickupRequest r) {
        return executeSync("POST", "/api/tax/bulk/pickup", r, TAX_RESPONSE_LIST);
    }
    @Override public CompletableFuture<List<Tax.TaxResponse>> pickupBulkTaxValidateAsync(Bulk.BulkPickupRequest r) {
        return executeAsync("POST", "/api/tax/bulk/pickup", r, TAX_RESPONSE_LIST);
    }

    @Override public Bulk.BulkSubmitResponse submitBulkSmartVmDataLookup(List<Map<String, Object>> records) {
        return executeSync("POST", "/api/qubitondatalookup/bulk/lookup", records, Bulk.BulkSubmitResponse.class);
    }
    @Override public CompletableFuture<Bulk.BulkSubmitResponse> submitBulkSmartVmDataLookupAsync(
            List<Map<String, Object>> records) {
        return executeAsync("POST", "/api/qubitondatalookup/bulk/lookup", records, Bulk.BulkSubmitResponse.class);
    }

    @Override public List<Map<String, Object>> pickupBulkSmartVmDataLookup(Bulk.BulkPickupRequest r) {
        return executeSync("POST", "/api/qubitondatalookup/bulk/pickup", r, MAP_LIST);
    }
    @Override public CompletableFuture<List<Map<String, Object>>> pickupBulkSmartVmDataLookupAsync(Bulk.BulkPickupRequest r) {
        return executeAsync("POST", "/api/qubitondatalookup/bulk/pickup", r, MAP_LIST);
    }

    /**
     * URL-encodes a single path segment (UTF-8). Caps the input length at 256 chars to
     * protect against pathologically large user-supplied identifiers that would blow up
     * URI parsing.
     */
    private static String encodePath(String segment) {
        if (segment == null) return "";
        if (segment.length() > 256) {
            throw new IllegalArgumentException(
                    "path segment too long: " + segment.length() + " > 256");
        }
        return URLEncoder.encode(segment, StandardCharsets.UTF_8)
                // URLEncoder encodes spaces as '+'; in path segments we want %20.
                .replace("+", "%20");
    }
}
