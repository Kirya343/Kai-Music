package org.kirya343.playback.internal.presentation.websocket;

import org.kirya343.audio.internal.dto.AudioChunkFeedback;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.internal.application.service.PlaybackSessionService;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.streaming.user.worker.UserStreamWorkerManager;
import org.kirya343.playback.internal.presentation.dto.SubscribePlaybackRequest;
import org.kirya343.security.api.annotations.controllers.Authenticated;
import org.kirya343.security.api.annotations.parameters.AuthUser;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller 
@Slf4j 
@RequiredArgsConstructor 
public class PlaybackWebSocketController {

    private final PlaybackSessionService playbackSessionService;
    private final UserStreamWorkerManager userStreamWorkerManager;
    
    @MessageMapping("/playback.reconnect")
    @Authenticated
    public void reconnect(
        @AuthUser UserAuthData authData
    ) {
        log.debug("Перезапуск сессии пользователя {}", authData.name());

        if (userStreamWorkerManager.exist(authData.sub())) {
            log.debug("Сессия пользователя {} уже активна", authData.name());
            return;
        }

        playbackSessionService.restoreSession(authData);
    }

    @MessageMapping("/playback.resync")
    @Authenticated
    public void resync(
        @AuthUser UserAuthData authData
    ) {
        log.debug("Ресинхронизация сессии пользователя {}", authData.name());

        playbackSessionService.resync(authData);
    }

    @MessageMapping("/playback.subscribe")
    @Authenticated
    public void subscribe(
        SubscribePlaybackRequest request,
        @AuthUser UserAuthData authData
    ) {
        PlaybackTarget target = new PlaybackTarget(request.type(), request.id());
        
        playbackSessionService.subscribe(authData, target);
    }

    @MessageMapping("/audio.feedback")
    @Authenticated
    public void feedback(
        AudioChunkFeedback chunk,
        @AuthUser UserAuthData authData
    ) {
        userStreamWorkerManager.get(authData.sub()).chunkRecived(chunk);
    }
}
