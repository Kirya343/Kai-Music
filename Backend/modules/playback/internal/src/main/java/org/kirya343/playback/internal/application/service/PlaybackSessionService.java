package org.kirya343.playback.internal.application.service;

import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.entity.UserPlayback;

import java.util.NoSuchElementException;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.infrastructure.persistence.repository.UserPlaybackRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorker;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playback.internal.infrastructure.streaming.user.worker.UserStreamWorker;
import org.kirya343.playback.internal.infrastructure.streaming.user.worker.UserStreamWorkerManager;
import org.kirya343.security.api.dto.UserAuthData;
import org.kirya343.user.internal.datasource.User;
import org.kirya343.user.internal.datasource.UserRepository;
import org.kirya343.user.dto.ShortUserDTO;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j 
@RequiredArgsConstructor
public class PlaybackSessionService {

    private final UserStreamWorkerManager audioStreamWorkerManager;
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    private final UserPlaybackRepository userPlaybackRepository;
    private final UserRepository userRepository;
    private final PlaybackStateRepository playbackStateRepository;

    public void subscribe(UserAuthData authData, PlaybackTarget uncheckedTarget) {

        PlaybackTarget target = uncheckedTarget.validate(authData.id());

        log.debug("Subscribing user to {}", target);

        PlaybackStreamWorker playbackWorker = playbackStreamWorkerManager.get(target);
        UserStreamWorker userWorker = audioStreamWorkerManager.get(authData.sub());

        User user = userRepository.findById(authData.id()).orElseThrow();

        userWorker.subscribe(playbackWorker, ShortUserDTO.ofUser(user));

        userPlaybackRepository.save(new UserPlayback(authData.id(), target.id(), target.type()));

        // broadcasting

        PlaybackState state = playbackStateRepository
            .findWithPlaylistByTargetIdAndTargetType(target.id(), target.type())
            .orElseGet(() -> playbackStateRepository.save(new PlaybackState(target, null)));
        
        log.debug(
            "Отправляем плейлист пользователю {}: {} треков", 
            state.getPlaylist().getId(), 
            state.getPlaylist().getQueue().size());

        userWorker.sendPlaylist(state.getPlaylist());
        userWorker.sendPlaybackMode(state.getPlaybackMode());
    }

    public void unsubscribe(UserAuthData authData) {
        UserStreamWorker worker = audioStreamWorkerManager.get(authData.sub());

        worker.finishStream();

        audioStreamWorkerManager.unregister(authData.sub());

        userPlaybackRepository.save(new UserPlayback(authData.id(), null, null));
    }

    public void restoreSession(UserAuthData authData) {
        log.debug("Пользователь {} восстанавливает сессию", authData.sub());

        try {
            UserPlayback userPlayback = userPlaybackRepository.findById(authData.id()).orElseThrow();

            PlaybackTarget target = PlaybackTarget.ofUserPlayback(userPlayback);

            subscribe(authData, target);
        } catch (NullPointerException | NoSuchElementException e) {
            log.warn("User didn't have saved playback");
        }
    }

    public void resync(UserAuthData authData) {
        PlaybackTarget target = userPlaybackRepository.findById(authData.id())
            .map(PlaybackTarget::ofUserPlayback)
            .orElseThrow();

        PlaybackStreamWorker playbackWorker = playbackStreamWorkerManager.get(target);
        UserStreamWorker userWorker = audioStreamWorkerManager.get(authData.sub());

        playbackWorker.resync(userWorker);
    }
}
