package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Thrown when the server returns 5xx after retries are exhausted.
 */
public class QubitonServerException extends QubitonException {
    private static final long serialVersionUID = 1L;

    /**
     * @param statusCode HTTP status (typically 500-599)
     * @param message    error message
     * @param raw        parsed error body
     */
    public QubitonServerException(int statusCode, String message, Map<String, Object> raw) {
        super(statusCode, message, raw);
    }
}
