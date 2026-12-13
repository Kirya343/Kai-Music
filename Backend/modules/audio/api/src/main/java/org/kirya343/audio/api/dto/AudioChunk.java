package org.kirya343.audio.api.dto;

public record AudioChunk(
    byte[] data,
    long sequence,
    long durationMs,
    boolean initialization
) {
}