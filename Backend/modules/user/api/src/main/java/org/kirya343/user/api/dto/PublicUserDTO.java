package org.kirya343.user.api.dto;

import java.util.Collection;
import java.util.List;

import org.kirya343.user.api.model.User;

public record PublicUserDTO(
    String sub,
    String name,
    String avatarUrl
) {

    public static PublicUserDTO ofModel(User user) {
        if (user == null) return null;
        return new PublicUserDTO(user.getSub(), user.getName(), user.getAvatarUrl());
    }

    public static List<PublicUserDTO> ofList(Collection<? extends User> users) {
        return users.stream().map(PublicUserDTO::ofModel).toList();
    }
}
