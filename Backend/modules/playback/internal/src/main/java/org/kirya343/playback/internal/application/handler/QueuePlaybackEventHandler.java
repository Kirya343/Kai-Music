package org.kirya343.playback.internal.application.handler;

import java.util.Optional;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.kirya343.playlist.api.event.QueueChangedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j 
@RequiredArgsConstructor
public class QueuePlaybackEventHandler {

    private final PlaybackStateRepository playbackStateRepository;
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    private final PlaylistApi playlistApi;
    
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional (propagation = Propagation.REQUIRES_NEW)
    public void handleQueueChanged(QueueChangedEvent event) {

        log.debug("Handle playlist changed: {}", event.playlistId());

        Optional<PlaybackState> playbackState = playbackStateRepository.findByPlaylistId(event.playlistId());

        if (playbackState.isPresent()) {

            PlaybackState existing = playbackState.get();

            PlaybackTarget target = PlaybackTarget.ofPlaybackState(existing);

            PlaylistDTO playlist = playlistApi.getFullPlaylistDTO(event.playlistId());

            log.debug(
                "Broadcating {} playlist {}: {} audios", 
                target, 
                event.playlistId(), 
                playlist.queue().size());

            playbackStreamWorkerManager.get(target)
                .broadcast(userWorker -> userWorker.sendPlaylist(playlist));
                
        } else {
            log.debug("Playback state of playlist {} not found", event.playlistId());
        }
    }
}
