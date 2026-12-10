package org.kirya343.playback.internal.application.command;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.security.api.dto.UserAuthData;

public sealed interface PlaybackCommand
    permits UpdatePlayback, ChangeTrack {

    UserAuthData user();
    PlaybackTarget target();
}
