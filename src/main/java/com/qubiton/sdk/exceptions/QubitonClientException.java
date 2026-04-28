package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Generic 4xx client-error exception for status codes that don't match a more specific
 * subclass (auth/not-found/rate-limit/validation). Use this when you need to distinguish
 * a generic client error (e.g. 410 Gone, 415 Unsupported Media Type, 451 Unavailable for
 * Legal Reasons) from the existing typed exceptions.
 *
 * <p>{@link QubitonValidationException} remains the catch-all for 400/422 to preserve
 * backwards compatibility — this class is intended for future use as the SDK refines its
 * error classification.
 */
public class QubitonClientException extends QubitonException {
    private static final long serialVersionUID = 1L;

    /**
     * @param statusCode HTTP status (typically in the 4xx range, excluding 401/403/404/422/429)
     * @param message    error message
     * @param raw        parsed error body
     */
    public QubitonClientException(int statusCode, String message, Map<String, Object> raw) {
        super(statusCode, message, raw);
    }
}
