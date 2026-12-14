package org.kirya343.playback.internal.application.service;

import org.kirya343.playback.api.PlaybackApi;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.infrastructure.persistence.entity.UserPlayback;
import org.kirya343.playback.internal.infrastructure.persistence.repository.UserPlaybackRepository;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playback.internal.infrastructure.streaming.user.worker.UserStreamWorkerManager;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaybackApiImpl implements PlaybackApi {
    
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    private final UserStreamWorkerManager userStreamWorkerManager;
    private final UserPlaybackRepository userPlaybackRepository;

    @Override
    public long countAllPlaybackWorkers() {
        return playbackStreamWorkerManager.countAll();
    }
    
    @Override
    public long countAllUserWorkers() {
        return userStreamWorkerManager.countAll();
    }

    public Long getRoomIdByUserId(Long userId) {
        UserPlayback playback = userPlaybackRepository.findById(userId).orElse(null);

        if (playback == null || playback.getTargetType() != PlaybackTargetType.ROOM) return null;

        return playback.getTargetId();
    }
}
