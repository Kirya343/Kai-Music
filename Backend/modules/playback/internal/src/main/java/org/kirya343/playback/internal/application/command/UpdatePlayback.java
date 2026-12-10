package org.kirya343.playback.internal.application.command;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;
import org.kirya343.security.api.dto.UserAuthData;

public record UpdatePlayback(
    PlaybackStateDTO state,
    UserAuthData user,
    PlaybackTarget target
) implements PlaybackCommand {}
