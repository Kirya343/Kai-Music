package org.kirya343.playback.api;

public interface PlaybackApi {
    
    long countAllPlaybackWorkers();
    long countAllUserWorkers();

    Long getRoomIdByUserId(Long userId);
}
