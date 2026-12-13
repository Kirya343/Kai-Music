package org.kirya343.playback.internal.application.handler;

import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.application.event.UpdatePlaybackEvent;
import org.kirya343.playback.internal.application.service.PlaybackQueryService;
import org.kirya343.playback.internal.application.service.PlaybackSessionService;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.room.dto.PlaybackSubscribeEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoomEventHandler {

    private final PlaybackStateRepository playbackStateRepository;
    private final PlaybackSessionService sessionService;
    private final PlaybackQueryService playbackQueryService;

    @Async
    @EventListener
    @Transactional
    public void handlePlayback(UpdatePlaybackEvent event) {

        PlaybackTarget target = event.target();
        
        
        PlaybackState state = playbackQueryService.findOrCreatePlaybackState(target);

        state.setPosition(event.stateDTO().position());
        state.setEntryId(event.stateDTO().entryId());
        state.setPaused(event.stateDTO().pause());
        state.setInitiatorName(event.stateDTO().user());
        
        playbackStateRepository.save(state);
    }

    @Async
    @EventListener
    public void handlePlaybackSubscribe(PlaybackSubscribeEvent event) {
        PlaybackTarget target = new PlaybackTarget(
            PlaybackTargetType.valueOf(event.type()), 
            event.id()
        );
        sessionService.subscribe(event.authData(), target);
    }
}
