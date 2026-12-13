package org.kirya343.playlist.api.model;


import java.time.Instant;

import org.kirya343.audio.api.model.AudioFile;
import org.kirya343.playlist.api.model.Playlist;

public interface QueueItem {

    Long getId();

    Playlist getPlaylist();

    AudioFile getAudio();

    Long getPosition();
    void setPosition(Long position);

    Long getAddedBy();

    Instant getCreatedAt();
}
