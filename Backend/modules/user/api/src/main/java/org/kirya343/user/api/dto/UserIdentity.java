package org.kirya343.user.api.dto;

import java.util.Collection;
import java.util.List;

import org.kirya343.user.api.enums.UserStatus;
import org.kirya343.user.api.model.User;

public record UserIdentity(
    Long id,
    String sub,
    String name,
    UserStatus status
) {

    public static UserIdentity ofModel(User user) {
        if (user == null) return null;
        return new UserIdentity(user.getId(), user.getSub(), user.getName(), user.getStatus());
    }

    public static List<UserIdentity> ofList(Collection<User> users) {
        return users.stream().map(UserIdentity::ofModel).toList();
    }
}
