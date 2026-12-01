package org.kirya343.playback.core.application.command;

import org.kirya343.playback.core.domain.dto.PlaybackTarget;
import org.kirya343.playback.core.presentation.dto.PlaybackStateDTO;
import org.kirya343.security.core.dto.UserAuthData;

public record UpdatePlayback(
    PlaybackStateDTO state,
    UserAuthData user,
    PlaybackTarget target
) implements PlaybackCommand {}
