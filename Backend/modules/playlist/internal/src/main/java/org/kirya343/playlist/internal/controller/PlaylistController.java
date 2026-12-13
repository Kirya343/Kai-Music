package org.kirya343.playlist.internal.controller;

import java.util.List;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.internal.dto.PlaylistCreateDTO;
import org.kirya343.playlist.internal.dto.queue.QueueItemCreateDTO;
import org.kirya343.playlist.internal.service.PlaylistCommandService;
import org.kirya343.playlist.internal.service.PlaylistQueryService;
import org.kirya343.playlist.internal.service.PlaylistQueueService;
import org.kirya343.security.api.annotations.controllers.Authenticated;
import org.kirya343.security.api.annotations.parameters.AuthUser;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController 
@Slf4j 
@RequiredArgsConstructor 
@RequestMapping("/playlist")
public class PlaylistController {

    private final PlaylistQueryService queryService;
    private final PlaylistCommandService commandService;
    private final PlaylistQueueService queueService;

    @GetMapping("/{playlistId}")
    @Authenticated
    public PlaylistDTO getPlaylist(
        @PathVariable Long playlistId,
        @AuthUser UserAuthData authData
    ) {
        return queryService.getFullPlaylistDTO(playlistId);
    }

    @GetMapping("/my")
    @Authenticated
    public List<PlaylistDTO> getMyPlaylist(
        @AuthUser UserAuthData authData
    ) {
        return queryService.getUserPlaylists(authData.id());
    }

    @PostMapping
    @Authenticated
    @Transactional 
    public PlaylistDTO createPlaylist(
        @RequestBody PlaylistCreateDTO dto,
        @AuthUser UserAuthData authData
    ) {

        Playlist playlist = commandService.createPlaylist(dto, authData);

        return PlaylistDTO.ofPlaylistShort(playlist);
    }

    @PostMapping("/{targetPlaylistId}/import")
    @Authenticated
    public void importPlaylist(
        @PathVariable Long targetPlaylistId, 
        @RequestParam Long playlistId,
        @AuthUser UserAuthData authData
    ) {
        queueService.importPlaylist(targetPlaylistId, playlistId, authData);
    }

    @DeleteMapping("/{playlistId}")
    @Authenticated
    public void deletePlaylist(
        @PathVariable Long playlistId,
        @AuthUser UserAuthData authData
    ) {
        commandService.deletePlaylist(playlistId, authData);
    }

    @PostMapping("/{playlistId}/queue")
    @Authenticated
    public void addToQueue(
        @PathVariable Long playlistId,
        @RequestBody List<QueueItemCreateDTO> list,
        @AuthUser UserAuthData authData
    ) {
        queueService.addQueueList(list, playlistId, authData);
    }

    @PostMapping("/liked")
    @Authenticated
    public void setAudiosLiked(
        @RequestBody List<QueueItemCreateDTO> list,
        @AuthUser UserAuthData authData
    ) {
        queueService.setAudiosLiked(list, authData);
    }

    @PostMapping("/{playlistId}/queue/rundom")
    @Authenticated
    public void addRundomTracks(
        @PathVariable Long playlistId,
        @RequestParam Integer amount,
        @AuthUser UserAuthData authData
    ) {
        queueService.addRundomTracks(amount, playlistId, authData);
    }

    @DeleteMapping("/{playlistId}/queue")
    @Authenticated
    public void removeFromQueue(
        @PathVariable Long playlistId,
        @RequestBody List<Long> list,
        @AuthUser UserAuthData authData
    ) {
        queueService.removeQueueList(list, playlistId, authData);
    }

    @DeleteMapping("/liked")
    @Authenticated
    public void unsetAudiosLiked(
        @RequestBody List<Long> list,
        @AuthUser UserAuthData authData
    ) {
        queueService.unsetAudiosLiked(list, authData);
    }
}
