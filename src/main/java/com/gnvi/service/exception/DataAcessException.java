package com.gnvi.service.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when an error occurs while accessing the database
 * or underlying data source (e.g., query failure, connection issue).
 * <p>This exception maps to HTTP status {@code 500 Internal Server Error}.
 */

public class DataAcessException extends RuntimeException {

    private final HttpStatus status;
    private final String errorMessage;

    public DataAcessException(String message) {
        super(message); // sets exception message
        this.errorMessage = message;
        this.status = HttpStatus.INTERNAL_SERVER_ERROR; // default 500
    }

    public DataAcessException(String message, HttpStatus status) {
        super(message);
        this.errorMessage = message;
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
