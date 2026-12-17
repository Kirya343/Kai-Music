package org.kirya343.authorization.internal.dto;

public record AuthResponse(
    Boolean success,
    String message
) {
}
