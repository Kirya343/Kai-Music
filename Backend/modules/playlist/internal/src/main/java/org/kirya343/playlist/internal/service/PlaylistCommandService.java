package org.kirya343.playlist.internal.service;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playlist.internal.datasource.model.Playlist;
import org.kirya343.playlist.internal.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.internal.dto.PlaylistCreateDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j 
@RequiredArgsConstructor 
public class PlaylistCommandService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistQueueService playlistQueueService;

    @Transactional 
    public Playlist createPlaylist(PlaylistCreateDTO dto, UserAuthData authData) {

        Playlist playlist = new Playlist(dto.title(), authData.id());

        Playlist saved = playlistRepository.save(playlist);

        if (dto != null && dto.audios() != null && dto.audios().size() > 0) {
            playlistQueueService.addQueueList(dto.audios(), saved.getId(), authData);
        }

        return saved;
    }

    public void deletePlaylist(Long playlistId, UserAuthData authData) {

        // TODO user permission check

        playlistRepository.deleteById(playlistId);
    }
}
