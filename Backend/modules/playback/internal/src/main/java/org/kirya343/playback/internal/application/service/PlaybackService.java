package org.kirya343.playback.internal.application.service;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.domain.enums.PlaybackMode;
import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.entity.UserPlayback;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.infrastructure.persistence.repository.UserPlaybackRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.model.QueueItem;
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
    private final UserPlaybackRepository userPlaybackRepository;
    private final PlaybackQueryService playbackQueryService;
    private final PlaylistApi playlistApi;
    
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

        PlaybackState playbackState = playbackQueryService.findOrCreatePlaybackState(target);

        playbackSessionService.subscribe(authData, target);

        Long queuePlaylistId = playbackState.getPlaylistId();

        playlistApi.clearPlaylistQueueAndPutAudio(queuePlaylistId, audioId, authData, playlistId);

        QueueItem qi = playlistApi.findByPlaylistIdAndAudioId(queuePlaylistId, audioId);

        playbackStreamWorkerManager.get(target).changeTrack(qi, authData.name());
    }
}
