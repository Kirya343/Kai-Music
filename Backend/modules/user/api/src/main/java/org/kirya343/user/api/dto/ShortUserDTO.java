package org.kirya343.user.api.dto;

import java.util.Collection;
import java.util.List;

import org.kirya343.user.api.model.User;

public record ShortUserDTO(
    String sub,
    String name,
    String avatarUrl
) {

    public static ShortUserDTO ofModel(User user) {
        if (user == null) return null;
        return new ShortUserDTO(user.getSub(), user.getName(), user.getAvatarUrl());
    }

    public static List<ShortUserDTO> ofList(Collection<User> users) {
        return users.stream().map(ShortUserDTO::ofModel).toList();
    }
}
