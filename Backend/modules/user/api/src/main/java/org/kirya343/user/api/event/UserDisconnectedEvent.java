package org.kirya343.user.api.event;

import org.kirya343.user.api.dto.UserIdentity;

public record UserDisconnectedEvent(
    UserIdentity authData
) {
}
