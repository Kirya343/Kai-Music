package org.kirya343.playlist.api.model;


import java.time.Instant;

public interface QueueItem {

    Long getId();

    Playlist getPlaylist();

    Long getAudioId();

    Long getPosition();
    void setPosition(Long position);

    Long getAddedBy();

    Instant getCreatedAt();
}
