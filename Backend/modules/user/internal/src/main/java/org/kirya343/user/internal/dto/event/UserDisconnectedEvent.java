package org.kirya343.user.dto.event;

import org.kirya343.security.api.dto.UserAuthData;

public record UserDisconnectedEvent(
    UserAuthData authData
) {
}
