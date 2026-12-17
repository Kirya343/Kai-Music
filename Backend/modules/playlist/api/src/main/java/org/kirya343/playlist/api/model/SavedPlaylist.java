package org.kirya343.playlist.api.model;

import java.time.Instant;

public interface SavedPlaylist {
    Long getId();

    Long getUserId();

    Playlist getPlaylist();

    Instant getSavedAt();
}
