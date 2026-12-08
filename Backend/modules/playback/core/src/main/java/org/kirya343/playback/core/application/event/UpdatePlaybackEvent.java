package org.kirya343.playback.core.application.event;

import org.kirya343.playback.core.domain.dto.PlaybackTarget;
import org.kirya343.playback.core.presentation.dto.PlaybackStateDTO;

public record UpdatePlaybackEvent(
    PlaybackTarget target,
    PlaybackStateDTO stateDTO
) {
}