package org.kirya343.user.internal.dto;

import java.util.List;

public record UsersPageRequest(
    List<UserDTO> users,
    int totalPages
) {
}
