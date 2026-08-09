package io.sedmugen.expensetracker.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when attempting to create or update a domain resource with duplicate unique attributes (e.g., email or category name).
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateResourceException extends RuntimeException {


    public DuplicateResourceException(String message) {
        super(message);
    }
}
