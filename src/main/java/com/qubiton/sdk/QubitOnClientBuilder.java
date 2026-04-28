package com.qubiton.sdk;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.qubiton.sdk.auth.OAuth2TokenManager;

import java.net.Authenticator;
import java.net.ProxySelector;
import java.net.http.HttpClient;
import java.time.Duration;

/**
 * Builder for {@link QubitOnClient}.
 *
 * <p>Validates that exactly one auth mode is configured: API key XOR (clientId + clientSecret).
 * Sensible defaults: connect timeout 10s, request timeout 30s, base URL from
 * {@link QubitOnEnvironment#PROD}, a shared {@link HttpClient}, and a JSON-permissive
 * {@link ObjectMapper}.
 */
public final class QubitOnClientBuilder {
    private String apiKey;
    private String clientId;
    private String clientSecret;
    private String tokenUrl;
    private String baseUrl;
    private QubitOnEnvironment environment;
    private HttpClient httpClient;
    private ObjectMapper objectMapper;
    private Duration connectTimeout;
    private Duration requestTimeout;
    private ProxySelector proxy;
    private Authenticator proxyAuth;
    private Integer maxAttempts;
    private Duration maxBackoff;

    QubitOnClientBuilder() {}

    /**
     * Use a static API key (forwarded via the lowercase {@code apikey} header). Mutually
     * exclusive with {@link #clientCredentials(String, String)}.
     */
    public QubitOnClientBuilder apiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    /**
     * Use a key + secret pair that the client will exchange for a JWE bearer token via
     * {@code POST /api/oauth/token}. Mutually exclusive with {@link #apiKey(String)}.
     */
    public QubitOnClientBuilder clientCredentials(String clientId, String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        return this;
    }

    /**
     * Override the OAuth token endpoint. Defaults to {@code <baseUrl>/api/oauth/token}.
     * Useful for sandbox-style isolation in tests.
     */
    public QubitOnClientBuilder tokenUrl(String tokenUrl) {
        this.tokenUrl = tokenUrl;
        return this;
    }

    /** Set an explicit base URL. Mutually exclusive with {@link #environment(QubitOnEnvironment)}. */
    public QubitOnClientBuilder baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }

    /** Pick a known environment (dev/qa/prod/staging/local). Mutually exclusive with {@link #baseUrl(String)}. */
    public QubitOnClientBuilder environment(QubitOnEnvironment environment) {
        this.environment = environment;
        return this;
    }

    /** Inject a pre-built {@link HttpClient}. */
    public QubitOnClientBuilder httpClient(HttpClient httpClient) {
        this.httpClient = httpClient;
        return this;
    }

    /** Inject a pre-built {@link ObjectMapper} (e.g. with custom modules registered). */
    public QubitOnClientBuilder objectMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        return this;
    }

    /** Connect timeout for the underlying HttpClient. Default: 10s. */
    public QubitOnClientBuilder connectTimeout(Duration connectTimeout) {
        this.connectTimeout = connectTimeout;
        return this;
    }

    /** Per-request timeout. Default: 30s. */
    public QubitOnClientBuilder requestTimeout(Duration requestTimeout) {
        this.requestTimeout = requestTimeout;
        return this;
    }

    /** Optional proxy selector. */
    public QubitOnClientBuilder proxy(ProxySelector proxy) {
        this.proxy = proxy;
        return this;
    }

    /**
     * Optional credentials authenticator for proxy authentication. Has no effect unless a
     * proxy is also configured via {@link #proxy(ProxySelector)} (and ignored when the caller
     * supplies a pre-built {@link HttpClient}).
     */
    public QubitOnClientBuilder proxyAuth(Authenticator proxyAuth) {
        this.proxyAuth = proxyAuth;
        return this;
    }

    /**
     * Maximum number of HTTP attempts (1 initial + retries). Default: 3. Must be at least 1.
     * Applies to retryable failures (5xx, 408, 429, transport errors).
     */
    public QubitOnClientBuilder maxAttempts(int maxAttempts) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be >= 1");
        }
        this.maxAttempts = maxAttempts;
        return this;
    }

    /** Hard cap on backoff duration between retries. Default: 30s. */
    public QubitOnClientBuilder maxBackoff(Duration maxBackoff) {
        if (maxBackoff == null || maxBackoff.isNegative() || maxBackoff.isZero()) {
            throw new IllegalArgumentException("maxBackoff must be a positive duration");
        }
        this.maxBackoff = maxBackoff;
        return this;
    }

    /** Build the client; throws {@link IllegalArgumentException} on misconfiguration. */
    public QubitOnClient build() {
        validate();
        return new QubitOnClient(this);
    }

    // ── package-private accessors used by QubitOnClient ───────────────────

    HttpClient httpClient() {
        if (httpClient != null) return httpClient;
        HttpClient.Builder hb = HttpClient.newBuilder()
                .connectTimeout(connectTimeout != null ? connectTimeout : Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL);
        if (proxy != null) hb.proxy(proxy);
        if (proxyAuth != null) hb.authenticator(proxyAuth);
        return hb.build();
    }

    ObjectMapper objectMapper() {
        if (objectMapper != null) return objectMapper;
        ObjectMapper m = new ObjectMapper();
        m.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        // Register the Java 8 date/time module (JSR-310) — without this, fields like
        // {@code LocalDate} (e.g. Risk.CreditAnalysisResponse.dateOfDecisioning) fail
        // deserialisation. Loaded reflectively to keep the dependency optional —
        // jackson-datatype-jsr310 is bundled by the jackson-bom in pom.xml.
        try {
            Class<?> jtmCls = Class.forName(
                    "com.fasterxml.jackson.datatype.jsr310.JavaTimeModule");
            Object jtm = jtmCls.getDeclaredConstructor().newInstance();
            m.registerModule((com.fasterxml.jackson.databind.Module) jtm);
            // Serialise dates/times as ISO-8601 strings, not numeric timestamps.
            m.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        } catch (ClassNotFoundException cnfe) {
            // jsr310 module not on classpath — LocalDate fields will fail at decode
            // time; users wanting date support should add the dependency.
        } catch (ReflectiveOperationException roe) {
            // Reflective load failed unexpectedly — surface a single warning via the
            // exception's stack trace; not throwing because the SDK still works for
            // non-LocalDate fields.
            roe.printStackTrace();
        }
        return m;
    }

    String apiKey() {
        return apiKey;
    }

    OAuth2TokenManager tokenManager(HttpClient http, ObjectMapper json) {
        return tokenManager(http, json, userAgentForOAuth());
    }

    /** Variant that takes the User-Agent string from {@link QubitOnClient} so both share it. */
    OAuth2TokenManager tokenManager(HttpClient http, ObjectMapper json, String userAgent) {
        if (clientId == null || clientId.isEmpty()) return null;
        String url = tokenUrl;
        if (url == null || url.isEmpty()) {
            url = baseUrlNormalized() + "/api/oauth/token";
        }
        return new OAuth2TokenManager(clientId, clientSecret, url, http, json,
                requestTimeoutOrDefault(),
                maxAttemptsOrDefault(),
                maxBackoffOrDefault(),
                userAgent);
    }

    String baseUrlNormalized() {
        String url = baseUrl != null && !baseUrl.isEmpty()
                ? baseUrl
                : (environment != null ? environment.getBaseUrl() : QubitOnEnvironment.PROD.getBaseUrl());
        // Trim trailing slash
        while (url.endsWith("/")) url = url.substring(0, url.length() - 1);
        return url;
    }

    Duration requestTimeoutOrDefault() {
        return requestTimeout != null ? requestTimeout : Duration.ofSeconds(30);
    }

    int maxAttemptsOrDefault() {
        return maxAttempts != null ? maxAttempts : QubitOnClient.DEFAULT_MAX_ATTEMPTS;
    }

    Duration maxBackoffOrDefault() {
        return maxBackoff != null ? maxBackoff : QubitOnClient.DEFAULT_MAX_BACKOFF;
    }

    /** UA string surfaced from the OAuth token request — mirrors the SDK UA exactly. */
    String userAgentForOAuth() {
        String javaVer = System.getProperty("java.version", "unknown");
        String osName = System.getProperty("os.name", "unknown");
        String osVer = System.getProperty("os.version", "");
        String os = osVer.isEmpty() ? osName : osName + " " + osVer;
        return "qubiton-java-sdk/" + QubitOnClient.SDK_VERSION + " (Java/" + javaVer + "; " + os + ")";
    }

    private void validate() {
        boolean hasApiKey = apiKey != null && !apiKey.isEmpty();
        boolean hasOauth = (clientId != null && !clientId.isEmpty())
                && (clientSecret != null && !clientSecret.isEmpty());
        if (hasApiKey && hasOauth) {
            throw new IllegalArgumentException(
                    "QubitOnClient: configure either apiKey() or clientCredentials() — not both");
        }
        if (!hasApiKey && !hasOauth) {
            throw new IllegalArgumentException(
                    "QubitOnClient: missing credentials — call apiKey(...) or clientCredentials(...)");
        }
        if (baseUrl != null && environment != null) {
            throw new IllegalArgumentException(
                    "QubitOnClient: configure either baseUrl() or environment() — not both");
        }
        if ((clientId != null) ^ (clientSecret != null)) {
            throw new IllegalArgumentException(
                    "QubitOnClient: clientCredentials() requires both clientId and clientSecret");
        }
    }
}
