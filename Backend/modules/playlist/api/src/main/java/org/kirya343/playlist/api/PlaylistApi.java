package org.kirya343.playlist.api;

import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.dto.PlaylistsRequest;
import org.kirya343.playlist.api.model.Playlist;
import org.springframework.data.domain.Page;

public interface PlaylistApi {
    
    Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request);

    Long getAudioIdByQueueItem(Long queueId);

    Playlist createPlaybackStatePlaylist(String targetName);
}
