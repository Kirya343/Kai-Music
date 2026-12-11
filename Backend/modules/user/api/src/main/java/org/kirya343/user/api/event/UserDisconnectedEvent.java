package org.kirya343.user.api.event;

import org.kirya343.authorization.api.dto.UserAuthData;

public record UserDisconnectedEvent(
    UserAuthData authData
) {
}
