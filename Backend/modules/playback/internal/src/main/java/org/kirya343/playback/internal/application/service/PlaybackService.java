package org.kirya343.playback.internal.application.service;

import java.util.List;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.domain.enums.PlaybackMode;
import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.entity.UserPlayback;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.infrastructure.persistence.repository.UserPlaybackRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playlist.internal.datasource.model.QueueItem;
import org.kirya343.playlist.internal.datasource.repository.PlaylistRepository;
import org.kirya343.playlist.internal.datasource.repository.QueueItemRepository;
import org.kirya343.playlist.internal.dto.queue.QueueItemCreateDTO;
import org.kirya343.playlist.internal.service.PlaylistQueueService;
import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.room.services.RoomCommandService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j 
@RequiredArgsConstructor 
public class PlaybackService {

    private final PlaybackStateRepository playbackStateRepository;
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    private final PlaybackSessionService playbackSessionService;
    private final RoomCommandService roomCommandService;
    private final QueueItemRepository queueItemRepository;
    private final PlaylistRepository playlistRepository;
    private final UserPlaybackRepository userPlaybackRepository;
    private final PlaylistQueueService playlistQueueService;
    
    public void updatePlaybackMode(PlaybackMode mode, UserAuthData authData) {
        UserPlayback userPlayback = userPlaybackRepository.findById(authData.id()).orElseThrow();

        playbackStateRepository.updatePlaybackMode(userPlayback.getTargetId(), userPlayback.getTargetType(), mode);

        playbackStreamWorkerManager.get(PlaybackTarget.ofUserPlayback(userPlayback))
            .broadcast(userWorker -> userWorker.sendPlaybackMode(mode));
    }
 
    @Transactional 
    public void playTrack(PlaybackTargetType targetType, Long audioId, Long playlistId, UserAuthData authData) {

        Long targetId = authData.id();

        if (targetType == PlaybackTargetType.ROOM) {
            ListeningRoom room = roomCommandService.createRoom(authData);
            targetId = room.getId();
        }

        PlaybackTarget target = new PlaybackTarget(targetType, targetId);

        PlaybackState playbackState = playbackStateRepository
            .findByTargetIdAndTargetType(targetId, targetType)
            .orElseGet(() -> playbackStateRepository.save(
                new PlaybackState(target, null)
            ));

        playbackSessionService.subscribe(authData, target);

        Long queuePlaylistId = playbackState.getPlaylist().getId();

        playlistRepository.deleteAllByPlaylistId(queuePlaylistId);

        playlistQueueService.addToQueue(queuePlaylistId, authData.id(), List.of(new QueueItemCreateDTO(audioId, null)));

        if (playlistId == null) {
            playlistQueueService.addRundomTracks(30, queuePlaylistId, authData);
        } else {

            // TODO добавить установку sourcePlaylistId для того чтобы привязать очередь к плейлисту
            playlistQueueService.importPlaylist(queuePlaylistId, playlistId, authData);
        }

        QueueItem qi = queueItemRepository.findByPlaylistIdAndAudioId(queuePlaylistId, audioId).orElse(null);

        playbackStreamWorkerManager.get(target).changeTrack(qi, authData.name());
    }
}
