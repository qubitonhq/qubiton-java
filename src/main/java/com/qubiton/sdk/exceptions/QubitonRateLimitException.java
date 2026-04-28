package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Thrown when the API returns 429 Too Many Requests. Use {@link #getRetryAfterSeconds()} to
 * read the parsed {@code Retry-After} header (supports both delta-seconds and HTTP-date forms).
 */
public class QubitonRateLimitException extends QubitonException {
    private static final long serialVersionUID = 1L;

    private final double retryAfterSeconds;

    /**
     * @param retryAfterSeconds seconds the caller should wait before retrying
     * @param raw               parsed error body
     */
    public QubitonRateLimitException(double retryAfterSeconds, Map<String, Object> raw) {
        super(429, extractMessage(raw), raw);
        this.retryAfterSeconds = retryAfterSeconds;
    }

    /** @return seconds to wait before retrying */
    public double getRetryAfterSeconds() { return retryAfterSeconds; }

    /**
     * Preserve the raw server message when present (e.g. quota-exhausted detail) so callers
     * see the actual cause; falls back to the generic "Rate limit exceeded" string.
     */
    private static String extractMessage(Map<String, Object> raw) {
        if (raw == null) return "Rate limit exceeded";
        Object err = raw.get("error");
        if (err instanceof String && !((String) err).isEmpty()) return (String) err;
        Object msg = raw.get("message");
        if (msg instanceof String && !((String) msg).isEmpty()) return (String) msg;
        Object detail = raw.get("detail");
        if (detail instanceof String && !((String) detail).isEmpty()) return (String) detail;
        return "Rate limit exceeded";
    }
}
