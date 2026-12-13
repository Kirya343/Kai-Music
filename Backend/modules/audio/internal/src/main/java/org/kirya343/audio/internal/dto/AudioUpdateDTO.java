package org.kirya343.audio.internal.dto;

public record AudioUpdateDTO(
    String title,
    String artist,
    String album,
    String coverUrl
) {}
