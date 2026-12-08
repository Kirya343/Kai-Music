package org.kirya343.playback.core.presentation.dto;

import org.kirya343.playback.core.domain.enums.PlaybackEventType;

public record PlaybackEvent(
    PlaybackEventType type
) {
}
