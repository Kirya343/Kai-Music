package org.kirya343.playback.core.presentation.dto;

import java.time.Instant;

import org.kirya343.playback.core.domain.enums.ChunkDeliveryStatus;

public record ChunkDelivery(
    Long sequence,
    ChunkDeliveryStatus status,
    Instant sentAt
) {
}
