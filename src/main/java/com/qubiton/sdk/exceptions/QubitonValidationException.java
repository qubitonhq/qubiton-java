package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Thrown for 4xx client errors that aren't auth, rate-limit, or not-found — typically 400
 * Bad Request, 422 Unprocessable Entity, etc.
 */
public class QubitonValidationException extends QubitonException {
    private static final long serialVersionUID = 1L;

    /**
     * @param statusCode HTTP status
     * @param message    error message
     * @param raw        parsed error body
     */
    public QubitonValidationException(int statusCode, String message, Map<String, Object> raw) {
        super(statusCode, message, raw);
    }
}
