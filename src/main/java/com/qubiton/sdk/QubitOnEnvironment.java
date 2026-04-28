package com.qubiton.sdk;

/**
 * Predefined QubitOn API environments.
 *
 * <p>Use with {@link QubitOnClientBuilder#environment(QubitOnEnvironment)} to avoid hardcoding
 * base URLs.
 */
public enum QubitOnEnvironment {
    /** Production: {@code https://api.qubiton.com} */
    PROD("https://api.qubiton.com"),

    /** Staging / pre-production smoke: {@code https://api-staging.qubiton.com} */
    STAGING("https://api-staging.qubiton.com"),

    /** QA / pre-production: {@code https://api-qa.qubiton.com} */
    QA("https://api-qa.qubiton.com"),

    /** Development: {@code https://api-dev.qubiton.com} */
    DEV("https://api-dev.qubiton.com"),

    /**
     * Local loopback (e.g. self-hosted Aspire host): {@code https://localhost:9800}.
     * Matches the {@code launchSettings.json} default for the QubitOn API. Uses HTTPS
     * (the local dev cert is a self-signed cert; supply a permissive {@link
     * java.net.http.HttpClient} via {@link QubitOnClientBuilder#httpClient(java.net.http.HttpClient)}
     * if you need to bypass cert validation in tests).
     */
    LOCAL("https://localhost:9800"),

    /**
     * Local loopback using plain HTTP: {@code http://localhost:9800}. Convenience for
     * local development where the API is configured without TLS, avoiding the need to
     * trust a self-signed cert.
     */
    LOCAL_HTTP("http://localhost:9800");

    private final String baseUrl;

    QubitOnEnvironment(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /** @return the base URL associated with this environment */
    public String getBaseUrl() {
        return baseUrl;
    }
}
