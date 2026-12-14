package org.kirya343.playlist.internal.eventhandlers;

import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.event.QueueChangedEvent;
import org.kirya343.playlist.internal.datasource.model.PlaylistModel;
import org.kirya343.playlist.internal.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.internal.service.PlaylistQueryService;
import org.kirya343.playlist.internal.service.PlaylistWebSocketService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j 
@RequiredArgsConstructor
public class QueuePlaylistEventHandler {

    private final PlaylistRepository playlistRepository;
    private final PlaylistWebSocketService playlistWebSocketService;
    private final PlaylistQueryService playlistQueryService;
    
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleQueueChanged(QueueChangedEvent event) {

        log.debug("Обновлён плейлист: {}", event.playlistId());

        PlaylistModel playlist = playlistRepository.findById(event.playlistId()).orElseThrow();

        if (playlist.getOwnerId() != null) {

            PlaylistDTO playlistDTO = playlistQueryService.getFullPlaylistDTO(event.playlistId());

            playlistWebSocketService.broadcastPlaylist(playlistDTO.owner().sub(), playlistDTO);
        }
    }
}
