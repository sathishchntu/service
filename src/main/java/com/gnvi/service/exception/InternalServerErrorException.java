package com.gnvi.service.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown for unexpected errors that occur inside the application
 * or due to system-level failures (e.g., null pointer, I/O error).
 * <p>This exception maps to HTTP status {@code 500 Internal Server Error}
 */

public class InternalServerErrorException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public InternalServerErrorException(String message) {
        super(message);
        this.error = "Internal Server Error"; // short label
        this.status = HttpStatus.INTERNAL_SERVER_ERROR; // 500
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
