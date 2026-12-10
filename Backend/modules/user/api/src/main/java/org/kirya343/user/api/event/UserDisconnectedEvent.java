package org.kirya343.user.api.event;

import org.kirya343.security.api.dto.UserAuthData;

public record UserDisconnectedEvent(
    UserAuthData authData
) {
}
