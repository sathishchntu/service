package com.gnvi.service.exception;

import com.gnvi.service.util.Constants;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a specific entity (record) cannot be found
 * in the database by its ID or unique identifier.
 * <p>This exception maps to HTTP status {@code 404 Not Found}.
 */

public class EntityNotFoundException extends RuntimeException {

    private final HttpStatus status;
    private final String error;

    public EntityNotFoundException(String entityName, Object id) {
        super(entityName + Constants.With_ID + id + Constants.NOT_FOUND);
        this.error = "Entity Not Found";  // short error label
        this.status = HttpStatus.NOT_FOUND;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}
