package org.kirya343.security.api.exceptions;

public class ForbiddenException extends RuntimeException {

    public ForbiddenException() {
        super("Authentication required");
    }
}

