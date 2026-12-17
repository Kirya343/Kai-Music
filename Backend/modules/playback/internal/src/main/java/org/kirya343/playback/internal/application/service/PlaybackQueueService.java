package org.kirya343.playback.internal.application.service;

import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.api.model.QueueItem;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j 
public class PlaybackQueueService {

    private final PlaybackStateRepository playbackStateRepository;
    private final PlaylistApi playlistApi;

    public QueueItem nextTrack(PlaybackTarget target) {

        PlaybackState playbackState = playbackStateRepository
            .findByTargetIdAndTargetType(target.id(), target.type())
            .orElseThrow();

        QueueItem queueItem = null;
        Playlist playlist = playlistApi.findPlaylistById(playbackState.getId()).orElseThrow(
            () -> new EntityNotFoundException("Playlist by playbackState (%s) not found".formatted(playbackState.getId())));

        if (playbackState.getEntryId() != null) {

            Long prevEntryId = playbackState.getEntryId();

            log.debug("prevEntryId: {}, playlistId: {}", prevEntryId, playlist.getId());

            queueItem = switch (playbackState.getPlaybackMode()) {

                case NORMAL ->
                    playlistApi.findNextTrack(playlist.getId(), prevEntryId)
                        .orElse(null);

                case REPEAT_ALL -> {
                    QueueItem next = playlistApi
                        .findNextTrack(playlist.getId(), prevEntryId)
                        .orElse(null);

                    if (next == null) {
                        next = playlistApi
                            .findFirstInPlaylist(playlist.getId())
                            .orElse(null);
                    }

                    yield next;
                }

                case REPEAT_ONE ->
                    playlistApi
                        .findByPlaylistIdAndId(playlist.getId(), prevEntryId)
                        .orElse(null);

                case SHUFFLE ->
                    playlistApi
                        .findRandomTrack(playlist.getId())
                        .orElse(null);
                
            };

            log.debug("Режим проигрывания: {}", playbackState.getPlaybackMode());
        } else {
            queueItem = playlistApi
                .findFirstInPlaylist(playlist.getId())
                .orElse(null);
        }

        if (queueItem == null) {
            throw new EntityNotFoundException("Нет подходящего трека для воспроизведения");
        }

        log.debug("Id следующего трека: {}", queueItem.getId());

        return queueItem;
    }

    public QueueItem prevTrack(PlaybackTarget target) {

        PlaybackState playbackState = playbackStateRepository
            .findByTargetIdAndTargetType(target.id(), target.type())
            .orElseThrow();

        QueueItem queueItem = null;
        Playlist playlist = playlistApi.findPlaylistById(playbackState.getPlaylistId()).orElseThrow(
            () -> new EntityNotFoundException("Playlist by playbackState (%s) not found".formatted(playbackState.getId())));

        if (playbackState.getEntryId() != null) {

            queueItem = playlistApi.findPrevTrack(playlist.getId(), playbackState.getEntryId()).orElse(null);
        }

        if (queueItem == null) {
            queueItem = playlistApi.findLastInPlaylist(playlist.getId()).orElse(null);
        }

        if (queueItem == null) {
            throw new EntityNotFoundException("Нет подходящего трека для воспроизведения");
        } 

        return queueItem;
    }
}