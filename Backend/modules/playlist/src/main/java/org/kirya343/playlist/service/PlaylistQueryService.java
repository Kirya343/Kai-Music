package org.kirya343.playlist.service;

import java.util.List;
import java.util.Optional;

import org.kirya343.playlist.datasource.PlaylistSpecification;
import org.kirya343.playlist.datasource.model.Playlist;
import org.kirya343.playlist.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.datasource.repository.QueueItemRepository;
import org.kirya343.playlist.dto.PlaylistDTO;
import org.kirya343.playlist.dto.PlaylistsRequest;
import org.kirya343.playlist.dto.queue.PlaylistQueueItemDTO;
import org.kirya343.playlist.dto.queue.QueueItemDTO;
import org.kirya343.playlist.enums.PlaylistType;
import org.kirya343.user.datasource.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@Service 
public class PlaylistQueryService {

    private final PlaylistRepository playlistRepository;
    private final UserRepository userRepository;
    private final QueueItemRepository queueItemRepository;
    
    public Playlist getOrCreatePlaylistByType(Long ownerId, PlaylistType type, String playlistName) {
        Optional<Playlist> playlist = playlistRepository.findPlaylistByTypeByOwnerId(ownerId, PlaylistType.LIKED);

        if (playlist.isEmpty()) {
            return playlistRepository.save(
                new Playlist(
                    "Liked songs", 
                    userRepository.getReferenceById(ownerId), 
                    PlaylistType.LIKED
                ));
        }

        return playlist.get();
    }

    public Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request) {
        if (request == null) return null;
        
        Page<Playlist> result = playlistRepository.findAll(
            PlaylistSpecification.search(request.query()),
            PageRequest.of(
                request.page(), 
                request.size(), 
                Sort.by("title").ascending()
            )
        );

        List<Long> playlistIds = result.getContent().stream().map(p -> p.getId()).toList();

        List<PlaylistQueueItemDTO> qis = queueItemRepository.findAllByPlaylistsIds(playlistIds);

        return result.map(p -> PlaylistDTO.ofPlaylist(p, QueueItemDTO.ofPlaylistItems(qis)));
    }

    public Playlist getOrCreateLikedPlaylist(Long ownerId) {
        return getOrCreatePlaylistByType(ownerId, PlaylistType.LIKED, "Liked songs");
    }

    public Playlist getOrCreateUploadedPlaylist(Long ownerId) {
        return getOrCreatePlaylistByType(ownerId, PlaylistType.UPLOADED, "Uploaded songs");
    }
}
