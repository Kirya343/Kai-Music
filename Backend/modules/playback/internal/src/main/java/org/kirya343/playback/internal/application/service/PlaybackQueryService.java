package org.kirya343.playback.internal.application.service;

import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.persistence.entity.PlaybackState;
import org.kirya343.playback.internal.infrastructure.persistence.repository.PlaybackStateRepository;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.playlist.api.model.Playlist;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaybackQueryService {

    private final PlaylistApi playlistApi;
    private final PlaybackStateRepository playbackStateRepository;

    public PlaybackState findOrCreatePlaybackState(PlaybackTarget target) {
        
        PlaybackState state = playbackStateRepository
            .findByTargetIdAndTargetType(target.id(), target.type())
            .orElseGet(() -> createPlaybackState(target, null));

        return playbackStateRepository.save(state);
    }
    
    public PlaybackState createPlaybackState(PlaybackTarget target, PlaybackStateDTO state) {
        
        Playlist playlist = playlistApi.createPlaybackStatePlaylist(target.toString());

        PlaybackState playbackState = new PlaybackState(target, state, playlist.getId());

        return playbackStateRepository.save(playbackState);
    }
}
