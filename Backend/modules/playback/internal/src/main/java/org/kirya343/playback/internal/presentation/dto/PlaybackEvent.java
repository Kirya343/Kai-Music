package org.kirya343.playback.internal.presentation.dto;

import org.kirya343.playback.internal.domain.enums.PlaybackEventType;

public record PlaybackEvent(
    PlaybackEventType type
) {
}
