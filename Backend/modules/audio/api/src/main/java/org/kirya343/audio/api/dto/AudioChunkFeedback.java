package org.kirya343.audio.api.dto;

import java.util.UUID;

public record AudioChunkFeedback(
    UUID streamId,
    long sequence,
    boolean initialization
) {
}