package org.kirya343.presence.playback;

import java.time.Instant;

import org.kirya343.user.api.dto.PublicUserDTO;

public record UserRuntime(
    PublicUserDTO user,
    Instant joinedAt
) {
}