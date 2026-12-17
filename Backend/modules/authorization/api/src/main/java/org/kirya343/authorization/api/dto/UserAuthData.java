package org.kirya343.authorization.api.dto;

import java.util.Objects;

import org.kirya343.user.api.enums.UserStatus;

public record UserAuthData(
    Long id,
    String sub,
    String name,
    UserStatus status
) {
    public UserAuthData {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(sub, "sub must not be null");
        Objects.requireNonNull(status, "status must not be null");
    }

    public static UserAuthData server() {
        return new UserAuthData(Long.valueOf(0), "", "Server", UserStatus.ACTIVE);
    }
}