package org.kirya343.user.internal.dto;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.kirya343.user.internal.datasource.UserModel;
import org.kirya343.security.api.enums.UserStatus;

public record FullUserDTO(
    String sub,
    String name,
    String avatarUrl,
    UserStatus status,

    LocalDateTime createdAt
) {
    public static FullUserDTO ofUser(UserModel user) {

        if (user == null) return null;

        return new FullUserDTO(
            user.getSub(),
            user.getName(),
            user.getAvatarUrl(),
            user.getStatus(),
            LocalDateTime.ofInstant(user.getCreatedAt(), ZoneId.systemDefault())
        );
    }
}