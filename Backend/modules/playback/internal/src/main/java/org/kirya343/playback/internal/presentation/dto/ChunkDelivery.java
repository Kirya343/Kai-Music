package org.kirya343.playback.internal.presentation.dto;

import java.time.Instant;

import org.kirya343.playback.internal.domain.enums.ChunkDeliveryStatus;

public record ChunkDelivery(
    Long sequence,
    ChunkDeliveryStatus status,
    Instant sentAt
) {
}
