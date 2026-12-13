package org.kirya343.playlist.api;

import java.util.Optional;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.dto.PlaylistsRequest;
import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.api.model.QueueItem;
import org.springframework.data.domain.Page;

public interface PlaylistApi {
    
    Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request);
    PlaylistDTO getFullPlaylistDTO(Long playlistId);

    Long getAudioIdByQueueItem(Long queueId);

    Playlist createPlaybackStatePlaylist(String targetName);

    QueueItem findByPlaylistIdAndAudioId(Long playlistId, Long audioId);

    void clearPlaylistQueueAndPutAudio(
        Long targetPlaylistId, 
        Long audioId, 
        UserAuthData authData, 
        Long sourcePlaylistId
    );
    
    Optional<? extends Playlist> findPlaylistById(Long playlistId);
    Optional<? extends QueueItem> findQueueItemById(Long playlistId);

    Optional<? extends QueueItem> findNextTrack(Long playlistId, Long entryId);
    Optional<? extends QueueItem> findPrevTrack(Long playlistId, Long entryId);

    Optional<? extends QueueItem> findFirstInPlaylist(Long playlistId);
    Optional<? extends QueueItem> findLastInPlaylist(Long playlistId);

    Optional<? extends QueueItem> findByPlaylistIdAndId(Long playlistId, Long entryId);
    Optional<? extends QueueItem> findRandomTrack(Long playlistId);
}
