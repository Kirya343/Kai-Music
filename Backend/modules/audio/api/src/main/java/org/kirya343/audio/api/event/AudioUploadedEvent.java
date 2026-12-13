package org.kirya343.audio.api.event;

public record AudioUploadedEvent(
    Long userId,
    Long audioId
) {
}
