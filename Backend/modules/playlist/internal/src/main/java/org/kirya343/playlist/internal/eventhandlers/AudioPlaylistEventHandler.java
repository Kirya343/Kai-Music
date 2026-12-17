package org.kirya343.playlist.internal.eventhandlers;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.kirya343.audio.api.event.AudioDeletedEvent;
import org.kirya343.audio.api.event.AudioUpdatedEvent;
import org.kirya343.audio.api.event.AudioUploadedEvent;
import org.kirya343.playlist.api.enums.PlaylistType;
import org.kirya343.playlist.api.event.QueueChangedEvent;
import org.kirya343.playlist.internal.datasource.model.PlaylistModel;
import org.kirya343.playlist.internal.datasource.model.QueueItemModel;
import org.kirya343.playlist.internal.datasource.repository.QueueItemRepository;
import org.kirya343.playlist.internal.dto.queue.QueueItemCreateDTO;
import org.kirya343.playlist.internal.service.PlaylistQueryService;
import org.kirya343.playlist.internal.service.PlaylistQueueService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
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
public class AudioPlaylistEventHandler {

    private final QueueItemRepository queueItemRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final PlaylistQueueService playlistQueueService;
    private final PlaylistQueryService playlistQueryService;
    
    @EventListener
    public void handleDeleted(AudioDeletedEvent event) {

        log.debug("deleting entries by audio {}", event.audioId());

        List<QueueItemModel> entries = queueItemRepository.findByAudioId(event.audioId());

        Set<Long> playlistsIds = entries.stream()
            .map(qi -> qi.getPlaylist().getId())
            .collect(Collectors.toSet());

        queueItemRepository.deleteAll(entries);

        queueItemRepository.flush();

        playlistsIds.forEach(id -> eventPublisher.publishEvent(new QueueChangedEvent(id)));
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void handleUpdated(AudioUpdatedEvent event) {

        List<QueueItemModel> entries = queueItemRepository.findByAudioId(event.audioId());

        Set<Long> playlistsIds = entries.stream()
            .map(qi -> qi.getPlaylist().getId())
            .collect(Collectors.toSet());

        playlistsIds.forEach(id -> eventPublisher.publishEvent(new QueueChangedEvent(id)));
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handleUploaded(AudioUploadedEvent event) {

        log.debug("AudioUploadedEvent handle: {}", event.audioId());

        PlaylistModel playlist = playlistQueryService.getOrCreatePlaylist(event.userId(), PlaylistType.UPLOADED);

        playlistQueueService.addToQueue(
            playlist.getId(), 
            event.userId(), 
            List.of(new QueueItemCreateDTO(event.audioId(), null))
        );
    }
}
