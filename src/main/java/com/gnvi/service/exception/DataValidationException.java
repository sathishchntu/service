package com.gnvi.service.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when provided input data fails validation rules
 * (e.g., invalid format, missing required fields).
 * <p>This exception maps to HTTP status {@code 400 Bad Request}.
 */

public class DataValidationException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public DataValidationException(String message) {
        super(message); // detailed message (e.g., "Email is invalid")
        this.error = "Validation Error"; // short error label
        this.status = HttpStatus.BAD_REQUEST; // 400
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
