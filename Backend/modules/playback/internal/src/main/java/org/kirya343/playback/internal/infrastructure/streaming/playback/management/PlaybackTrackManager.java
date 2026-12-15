package org.kirya343.playback.internal.infrastructure.streaming.playback.management;

import org.kirya343.audio.api.AudioApi;
import org.kirya343.audio.api.model.AudioFile;
import org.kirya343.audio.api.service.Fmp4Chunker;
import org.kirya343.playback.internal.application.service.PlaybackQueueService;
import org.kirya343.playback.internal.domain.dto.PlaybackContext;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.model.QueueItem;

import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RequiredArgsConstructor 
public class PlaybackTrackManager {

    private final PlaybackTarget target;

    private final PlaybackQueueService queueService;
    private final PlaylistApi playlistApi;
    private final AudioApi audioApi;

    @Getter 
    private volatile PlaybackContext currentPlayback;

    public PlaybackContext applyState(PlaybackStateDTO state) {

        log.debug(
            "applyState {}", 
            state.toString()
        );

        if (currentPlayback == null) {

            log.debug(
                "CurrentPlayback is null, fetching audio by entry {}", 
                state.entryId()
            );

            AudioFile audio = getAudioByQueueItem(state.entryId());

            currentPlayback = createPlaybackContext(audio);
        } 

        PlaybackContext context = currentPlayback;

        context.applyState(state);

        return context;
    }
    
    public void changeTrack(String initiator) {

        try {
            QueueItem entry = queueService.nextTrack(target);

            log.debug("Found next track: {}", entry.getId());

            changeTrack(entry, initiator);

        } catch (EntityNotFoundException e) {

            log.debug("Exception while auto-switching track:", e);

            PlaybackContext context = currentPlayback;

            if (context == null) return;

            PlaybackStateDTO newState = new PlaybackStateDTO(
                initiator,
                context.getState().entryId(),
                (double) context.getAudio().getDuration(),
                true
            );

            applyState(newState);
        }
    }

    public PlaybackContext changeTrack(QueueItem entry, String initiator) {
        log.debug("Changing track, new entry: {}", entry.getId());

        AudioFile audio = getAudioByQueueItem(entry.getId());

        currentPlayback = createPlaybackContext(audio);

        PlaybackStateDTO newState = new PlaybackStateDTO(
            initiator,
            entry.getId(),
            0.0,
            false
        );

        applyState(newState);

        return currentPlayback;
    }

    private PlaybackContext createPlaybackContext(AudioFile audioFile) {
        return new PlaybackContext(
            audioFile,
            loadChunker(audioFile)
        );
    }

    private Fmp4Chunker loadChunker(AudioFile audioFile) {

        if (audioFile == null) {
            throw new IllegalStateException("Audiofile for chunker not found");
        }

        return audioApi.createChunker(audioFile);
    }

    private AudioFile getAudioByQueueItem(Long entryId) {

        Long audioId = playlistApi.getAudioIdByQueueItem(entryId);

        AudioFile audioFile = audioApi.findById(audioId).orElse(null);

        return audioFile;
    }
}
