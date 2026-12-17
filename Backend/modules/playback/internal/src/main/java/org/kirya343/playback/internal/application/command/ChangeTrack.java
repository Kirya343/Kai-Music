package org.kirya343.playback.internal.application.command;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;

public record ChangeTrack(
    String changing,
    UserAuthData user,
    PlaybackTarget target
) implements PlaybackCommand {}