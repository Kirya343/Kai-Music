package org.kirya343.playback.internal.application.event;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;

public record UpdatePlaybackEvent(
    PlaybackTarget target,
    PlaybackStateDTO stateDTO
) {
}