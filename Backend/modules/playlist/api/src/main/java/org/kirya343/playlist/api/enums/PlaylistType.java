package org.kirya343.playlist.api.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
public enum PlaylistType {
    STANDARD(""),
    UPLOADED("Uploaded songs"),
    LIKED("Liked songs"),
    PLAYBACK_QUEUE("");

    @Getter 
    private final String title;
}
