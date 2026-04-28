package com.qubiton.sdk.exceptions;

import java.util.Map;

/**
 * Thrown when the API returns 401 Unauthorized or 403 Forbidden. The actual status code is
 * preserved via {@link #getStatusCode()}; do not assume 401 because both 401 and 403 may be
 * returned by the server depending on the failure mode (invalid credentials vs revoked access).
 */
public class QubitonAuthException extends QubitonException {
    private static final long serialVersionUID = 1L;

    /**
     * @param statusCode HTTP status (401 or 403)
     * @param message    error message from the server
     * @param raw        parsed error body
     */
    public QubitonAuthException(int statusCode, String message, Map<String, Object> raw) {
        super(statusCode, message, raw);
    }

    /**
     * @param statusCode HTTP status (401 or 403)
     * @param message    error message from the server
     * @param raw        parsed error body
     * @param cause      underlying transport-level cause (network failure, parse error)
     */
    public QubitonAuthException(int statusCode, String message, Map<String, Object> raw, Throwable cause) {
        super(statusCode, message, raw, cause);
    }
}
