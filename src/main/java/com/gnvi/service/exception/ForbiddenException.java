package com.gnvi.service.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a user attempts to perform an action
 * they do not have sufficient privileges to execute.
 *
 * <p>This exception maps to HTTP status {@code 403 Forbidden}.
 */

public class ForbiddenException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public ForbiddenException(String action) {
        super("You are not allowed to perform this action: " + action);
        this.error = "Forbidden"; // short error label
        this.status = HttpStatus.FORBIDDEN; // 403
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
