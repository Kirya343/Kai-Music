package org.kirya343.playlist.internal.dto.queue;

public record QueueItemCreateDTO(
    Long audioId,
    Long position
) {
}
