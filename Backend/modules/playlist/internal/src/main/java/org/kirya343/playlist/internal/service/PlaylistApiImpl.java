package org.kirya343.playlist.internal.service;

import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.dto.PlaylistsRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaylistApiImpl implements PlaylistApi {

    private final PlaylistQueryService playlistQueryService;
    
    public Page<PlaylistDTO> getPlaylistsPage(PlaylistsRequest request) {
        return playlistQueryService.getPlaylistsPage(request);
    }
}
