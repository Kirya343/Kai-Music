package org.kirya343.playlist.api.model;

import java.time.Instant;
import java.util.List;
import java.util.Set;

import org.kirya343.playlist.api.enums.PlaylistType;

public interface Playlist {
    Long getId();

    String getCode();

    Long getOwnerId();

    Long getPosition();

    String getTitle();
    void setTitle(String title);

    List<? extends QueueItem> getQueue();

    PlaylistType getType();

    Long getSourcePlaylistId();

    Instant getCreatedAt();

    Set<? extends SavedPlaylist> getSavedBy();

    boolean isPublic();
    void setPublic(boolean isPublic);
}
