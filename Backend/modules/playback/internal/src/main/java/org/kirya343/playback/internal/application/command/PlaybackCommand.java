package org.kirya343.playback.internal.application.command;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;

public sealed interface PlaybackCommand
    permits UpdatePlayback, ChangeTrack {

    UserAuthData user();
    PlaybackTarget target();
}
