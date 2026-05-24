package com.gnvi.service.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when no data is found for a given query
 * (e.g., searching by filter criteria but result set is empty).
 * <p>This exception maps to HTTP status {@code 404 Not Found}.
 */

public class NoDataFoundException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public NoDataFoundException(String message) {
        super(message); // full detailed message
        this.error = "No Data Found"; // short error label
        this.status = HttpStatus.NOT_FOUND; // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
