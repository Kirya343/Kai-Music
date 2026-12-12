package org.kirya343.playlist.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.kirya343.playlist.datasource.PlaylistSpecification;
import org.kirya343.playlist.datasource.model.Playlist;
import org.kirya343.playlist.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.datasource.repository.QueueItemRepository;
import org.kirya343.playlist.dto.PlaylistDTO;
import org.kirya343.playlist.dto.PlaylistsRequest;
import org.kirya343.playlist.dto.queue.PlaylistQueueItemDTO;
import org.kirya343.playlist.dto.queue.QueueItemDTO;
import org.kirya343.playlist.enums.PlaylistType;
import org.kirya343.user.api.UserApi;
import org.kirya343.user.api.dto.PublicUserDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@Service 
public class PlaylistQueryService {

    private final PlaylistRepository playlistRepository;
    private final QueueItemRepository queueItemRepository;
    private final UserApi userApi;
    
    public Playlist getOrCreatePlaylistByType(Long ownerId, PlaylistType type, String playlistName) {
        Optional<Playlist> playlist = playlistRepository.findPlaylistByTypeByOwnerId(ownerId, PlaylistType.LIKED);

        if (playlist.isEmpty()) {
            return playlistRepository.save(
                new Playlist(
                    "Liked songs", 
                    ownerId, 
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

        Set<Long> ownerIds = result.getContent().stream()
            .map(Playlist::getOwnerId)
            .collect(Collectors.toSet());

        Map<Long, PublicUserDTO> owners = userApi.getShortUsers(ownerIds);

        return result.map(p -> PlaylistDTO.ofPlaylist(
            p, 
            owners.get(p.getOwnerId()),
            QueueItemDTO.ofListForPlaylist(p.getId(), qis)
        ));
    }

    public Playlist getOrCreatePlaylist(Long ownerId, PlaylistType type) {
        return getOrCreatePlaylistByType(ownerId, type, type.getTitle());
    }
}
