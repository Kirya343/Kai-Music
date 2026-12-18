package org.kirya343.playback.internal.presentation.http;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorker;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;
import org.kirya343.playback.internal.presentation.dto.RoomPlaybackDTO;
import org.kirya343.room.datasource.ListeningRoomRepository;
import org.kirya343.room.dto.RoomDTO;
import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.application.command.ChangeTrack;
import org.kirya343.playback.internal.application.command.PlaybackCommand;
import org.kirya343.playback.internal.application.command.UpdatePlayback;
import org.kirya343.playback.internal.application.service.PlaybackService;
import org.kirya343.playback.internal.application.service.PlaybackSessionService;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.domain.enums.PlaybackMode;
import org.kirya343.security.api.annotations.controllers.Authenticated;
import org.kirya343.security.api.annotations.controllers.PublicEndpoint;
import org.kirya343.security.api.annotations.parameters.AuthUser;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/playback")
public class PlaybackController {

    private final PlaybackStateRepository playbackStateRepository;
    private final PlaybackSessionService playbackSessionService;
    private final PlaybackService playbackService;
    private final Map<String, Long> lastUpdate = new ConcurrentHashMap<>();
    private static final long UPDATE_DELAY_MS = 300;
    private final ApplicationEventPublisher eventPublisher;
    private final ListeningRoomRepository listeningRoomRepository;
    
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    
    @GetMapping("/playback-state")
    @Authenticated
    public PlaybackStateDTO getPlaybackState(
        @PathVariable Long targetId,
        @RequestParam PlaybackTargetType targetType,
        @AuthUser UserAuthData authData
    ) {

        PlaybackState state = playbackStateRepository
            .findByTargetIdAndTargetType(targetId, targetType)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return PlaybackStateDTO.ofState(state);
    }
    
    @PostMapping("/update-state")
    @Authenticated
    public void updatePlaybackState(
        @RequestBody PlaybackStateDTO state,
        @AuthUser UserAuthData authData
    ) {

        if (shouldIgnore(authData.id(), "updatePlayback")) {
            return;
        }

        PlaybackCommand cmd = new UpdatePlayback(state, authData, null);

        eventPublisher.publishEvent(cmd);
    }

    @PostMapping("/change-track")
    @Authenticated
    public void changeTrack(
        @RequestParam String changing,
        @AuthUser UserAuthData authData
    ) {

        if (shouldIgnore(authData.id(), "changeTrack")) {
            return;
        }

        PlaybackCommand cmd = new ChangeTrack(changing, authData, null);

        eventPublisher.publishEvent(cmd);
    }

    @PostMapping("/subscribe")
    @Authenticated
    public void subscribe(
        @RequestParam PlaybackTargetType targetType,
        @RequestParam Long targetId,
        @AuthUser UserAuthData authData
    ) {
        playbackSessionService.subscribe(
            authData, 
            new PlaybackTarget(targetType, targetId)
        );
    }

    @PostMapping("/unsubscribe")
    @Authenticated
    public void unsubscribe(
        @AuthUser UserAuthData authData
    ) {
        playbackSessionService.unsubscribe(authData);
    }

    @PostMapping("/mode")
    @Authenticated
    public void updatePlaybackMode(
        @RequestParam PlaybackMode mode,
        @AuthUser UserAuthData authData
    ) {
        playbackService.updatePlaybackMode(mode, authData);
    }

    @PostMapping("/play")
    @Authenticated
    public void updatePlaybackMode(
        @RequestParam PlaybackTargetType targetType,
        @RequestParam Long audioId,
        @RequestParam(required = false) Long playlistId,
        @AuthUser UserAuthData authData
    ) {
        playbackService.playTrack(targetType, audioId, playlistId, authData);
    }

    @GetMapping("/live/rooms")
    @PublicEndpoint
    public List<RoomPlaybackDTO> getMainPage() {

        List<PlaybackStreamWorker> roomWorkers = playbackStreamWorkerManager.get(PlaybackTargetType.ROOM);

        List<RoomDTO> rooms = listeningRoomRepository.findDTOsByIds(
            roomWorkers.stream().map(w -> w.getTarget().id()).toList()
        );

        return roomWorkers.stream().map(worker -> 
            new RoomPlaybackDTO(
                rooms.stream().filter(r -> r.id() == worker.getTarget().id()).findFirst().orElse(null), 
                worker.getPresence().countAll(), 
                AudioDTO.ofAudioFile(worker.getContext() != null ? worker.getContext().getAudio() : null)
            )).toList();

    }

    private boolean shouldIgnore(Long userId, String action) {
        long now = System.currentTimeMillis();

        String key = userId + ":" + action;

        Long last = lastUpdate.get(key);

        if (last != null && now - last < UPDATE_DELAY_MS) {
            return true;
        }

        lastUpdate.put(key, now);
        return false;
    }
}
