package org.kirya343.playback.internal.domain.dto;

import org.kirya343.audio.api.model.AudioFile;
import org.kirya343.audio.internal.services.util.Fmp4Chunker;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Getter 
@Slf4j 
public class PlaybackContext {
    
    private AudioFile audio;
    private Fmp4Chunker chunker;

    private PlaybackStateDTO state;

    private double playbackStartedAt = System.nanoTime();

    public PlaybackContext(
        AudioFile audio,
        Fmp4Chunker chunker
    ) {
        this.audio = audio;
        this.chunker = chunker;
    }

    public void applyState(PlaybackStateDTO state) {
        this.state = state;

        playbackStartedAt = System.nanoTime();
    }

    public PlaybackStateDTO getState() { 
        return state;
    }

    public PlaybackStateDTO getCurrentState() {
        if (state == null) return null;

        return new PlaybackStateDTO(
            state.user(),
            state.entryId(),
            getCurrentPosition(),
            state.pause()
        );
    }

    public double getCurrentPosition() {

        if (state.pause()) {
            return state.position();
        }

        double elapsed = (System.nanoTime() - playbackStartedAt) / 1_000_000_000.0;

        return Math.min(state.position() + elapsed, audio.getDuration());
    }

    public boolean needChangeTrack() {

        if (audio == null || audio.getDuration() == null) {
            return false;
        }

        double position = getCurrentPosition();
        long audioDuration = audio.getDuration();

        boolean needChange = audioDuration > 0 && position >= audioDuration;

        if (needChange) {
            log.debug("Sending NEXT event: becouse position({}) is after audioDuration({})",
                position,
                audioDuration
            );
        }

        return needChange;
    }
}
