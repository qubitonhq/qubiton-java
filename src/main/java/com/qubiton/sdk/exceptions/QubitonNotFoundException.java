package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Thrown when the API returns 404 Not Found.
 */
public class QubitonNotFoundException extends QubitonException {
    private static final long serialVersionUID = 1L;

    /**
     * @param message error message
     * @param raw     parsed error body
     */
    public QubitonNotFoundException(String message, Map<String, Object> raw) {
        super(404, message, raw);
    }
}
