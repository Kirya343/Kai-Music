package org.kirya343.playlist.internal.service;

import java.util.Optional;

import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.dto.PlaylistsRequest;
import org.kirya343.playlist.api.model.Playlist;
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

    private final PlaylistQueryService playlistQueryService;
    private final QueueItemRepository queueItemRepository;
    private final PlaylistRepository playlistRepository;
    
    public Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request) {
        return playlistQueryService.getPlaylistsPage(request);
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
}
