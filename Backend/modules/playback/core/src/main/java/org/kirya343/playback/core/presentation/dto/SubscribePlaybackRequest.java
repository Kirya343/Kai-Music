package org.kirya343.playback.core.presentation.dto;

import org.kirya343.playback.core.domain.enums.PlaybackTargetType;

public record SubscribePlaybackRequest(
    PlaybackTargetType type,
    Long id
) {
}
