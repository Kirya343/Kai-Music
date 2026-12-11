package org.kirya343.playback.internal.application.command;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;

public record UpdatePlayback(
    PlaybackStateDTO state,
    UserAuthData user,
    PlaybackTarget target
) implements PlaybackCommand {}
