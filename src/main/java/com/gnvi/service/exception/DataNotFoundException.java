package com.gnvi.service.exception;

import com.gnvi.service.util.Constants;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a patient with the given ID
 * cannot be found in the system.
 * <p>This exception maps to HTTP status {@code 404 Not Found}.
 */
public class DataNotFoundException extends Exception {
    private final HttpStatus status;
    private final String error;

    public DataNotFoundException(String entityName, Object id) {
        super(entityName + Constants.With_ID + id + Constants.NOT_FOUND);
        this.error = entityName + " not found";  // short, clean error
        this.status = HttpStatus.NOT_FOUND; // 404
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}

