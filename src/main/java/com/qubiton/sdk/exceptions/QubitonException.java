package com.qubiton.sdk.exceptions;

import java.util.Collections;
import java.util.Map;

/**
 * Base exception thrown by the QubitOn SDK for all API errors.
 *
 * <p>The HTTP status code (when available) is exposed via {@link #getStatusCode()}, the parsed
 * server error envelope via {@link #getRaw()}, and the API's {@code error} message becomes the
 * exception message. A status code of {@code 0} indicates a transport-level error
 * (timeout, connection refused, parse failure) where the server never produced a response.
 */
public class QubitonException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int statusCode;
    private final transient Map<String, Object> raw;

    /**
     * Creates a QubitonException with the given HTTP status code, message, and parsed body.
     *
     * @param statusCode HTTP status code (or 0 for transport errors)
     * @param message    user-facing message; typically taken from the {@code error} field
     * @param raw        parsed JSON body of the error response, or empty map if none
     */
    public QubitonException(int statusCode, String message, Map<String, Object> raw) {
        super("[" + statusCode + "] " + message);
        this.statusCode = statusCode;
        this.raw = raw == null ? Collections.emptyMap() : raw;
    }

    /**
     * Creates a QubitonException with the given HTTP status code and message.
     *
     * @param statusCode HTTP status code (or 0 for transport errors)
     * @param message    user-facing message
     */
    public QubitonException(int statusCode, String message) {
        this(statusCode, message, Collections.emptyMap());
    }

    /**
     * Creates a QubitonException wrapping an underlying transport cause.
     *
     * @param statusCode HTTP status code (or 0 for transport errors)
     * @param message    user-facing message
     * @param cause      underlying exception
     */
    public QubitonException(int statusCode, String message, Throwable cause) {
        super("[" + statusCode + "] " + message, cause);
        this.statusCode = statusCode;
        this.raw = Collections.emptyMap();
    }

    /**
     * Creates a QubitonException with parsed body AND a wrapped underlying cause.
     *
     * @param statusCode HTTP status code (or 0 for transport errors)
     * @param message    user-facing message
     * @param raw        parsed JSON body of the error response, or empty map if none
     * @param cause      underlying exception
     */
    public QubitonException(int statusCode, String message, Map<String, Object> raw, Throwable cause) {
        super("[" + statusCode + "] " + message, cause);
        this.statusCode = statusCode;
        this.raw = raw == null ? Collections.emptyMap() : raw;
    }

    /** @return HTTP status code, or 0 when there was no HTTP response */
    public int getStatusCode() { return statusCode; }

    /** @return parsed error response body (may be empty) */
    public Map<String, Object> getRaw() { return raw; }
}
