package org.kirya343.playlist.internal.service;

import java.util.Optional;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.dto.PlaylistsRequest;
import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.api.model.QueueItem;
import org.kirya343.playlist.internal.datasource.model.PlaylistModel;
import org.kirya343.playlist.internal.datasource.model.QueueItemModel;
import org.kirya343.playlist.internal.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.internal.datasource.repository.QueueItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaylistApiImpl implements PlaylistApi {

    private final PlaylistQueryService queryService;
    private final QueueItemRepository queueItemRepository;
    private final PlaylistRepository playlistRepository;
    private final PlaylistQueueService queueService;
    
    public Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request) {
        return queryService.getPlaylistsPage(request);
    }

    public Long getAudioIdByQueueItem(Long queueId) {
        Optional<QueueItemModel> queueEntry = queueItemRepository.findById(queueId);

        Long audioId = null;

        if (queueEntry.isPresent()) {
            audioId = queueEntry.get().getAudioId();
        }
        
        return audioId;
    };

    public Playlist createPlaybackStatePlaylist(String targetName) {
        return playlistRepository.save(PlaylistModel.forPlaybackState(targetName));
    }

    public QueueItem findByPlaylistIdAndAudioId(Long playlistId, Long audioId) {
        return queueItemRepository.findByPlaylistIdAndAudioId(playlistId, audioId).orElse(null);
    }

    public void clearPlaylistQueueAndPutAudio(
        Long targetPlaylistId, 
        Long audioId, 
        UserAuthData authData, 
        Long sourcePlaylistId
    ) {
        queueService.clearPlaylistQueueAndPutAudio(
            targetPlaylistId, 
            audioId, 
            authData, 
            sourcePlaylistId
        );
    };

    public Optional<PlaylistModel> findPlaylistById(Long playlistId) {
        return playlistRepository.findById(playlistId);
    }

    public Optional<QueueItemModel> findQueueItemById(Long entryId) {
        return queueItemRepository.findById(entryId);
    }

    public Optional<QueueItemModel> findNextTrack(Long playlistId, Long entryId) {
        return queueItemRepository.findNextTrack(playlistId, entryId);
    }

    public Optional<QueueItemModel> findPrevTrack(Long playlistId, Long entryId) {
        return queueItemRepository.findPrevTrack(playlistId, entryId);
    }

    public Optional<QueueItemModel> findFirstInPlaylist(Long playlistId) {
        return queueItemRepository.findFirstInPlaylist(playlistId);
    }

    public Optional<QueueItemModel> findLastInPlaylist(Long playlistId) {
        return queueItemRepository.findLastInPlaylist(playlistId);
    }

    public Optional<QueueItemModel> findByPlaylistIdAndId(Long playlistId, Long entryId) {
        return queueItemRepository.findByPlaylistIdAndId(playlistId, entryId);
    };

    public Optional<QueueItemModel> findRandomTrack(Long playlistId) {
        return queueItemRepository.findRandomTrack(playlistId);
    }

    public PlaylistDTO getFullPlaylistDTO(Long playlistId) {
        return queryService.getFullPlaylistDTO(playlistId);
    }
}
