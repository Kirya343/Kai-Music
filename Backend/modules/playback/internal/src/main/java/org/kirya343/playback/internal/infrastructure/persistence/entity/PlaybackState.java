package org.kirya343.playback.internal.infrastructure.persistence.entity;

import java.time.Duration;
import java.time.Instant;

import org.hibernate.annotations.UpdateTimestamp;
import org.kirya343.playback.api.enums.PlaybackTargetType;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.domain.enums.PlaybackMode;
import org.kirya343.playback.internal.presentation.dto.PlaybackStateDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table (
    name = "playback_state",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_playback_target",
            columnNames = {"target_id", "target_type"}
        )
    }
)
@NoArgsConstructor
public class PlaybackState {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double position = 0.0;

    @Column(name = "audio_id")
    private Long entryId;

    @Column(nullable = false)
    private boolean paused = true;

    @UpdateTimestamp
    private Instant lastUpdate;

    private String initiatorName;

    private Long targetId;

    @Enumerated(EnumType.STRING)
    private PlaybackTargetType targetType;

    @Enumerated(EnumType.STRING)
    private PlaybackMode playbackMode = PlaybackMode.NORMAL;

    @Column(nullable = false)
    private Long playlistId;

    public PlaybackState(PlaybackTarget target, PlaybackStateDTO state, Long playlistId) {
        this.targetId = target.id();
        this.targetType = target.type();

        if (state != null) {
            this.entryId = state.entryId();
            this.position = state.position();
            this.paused = state.pause();
            this.initiatorName = state.user();
        }

        this.playlistId = playlistId;
    }

    public double getCurrentPosition() {
        if (paused) {
            return position;
        }
        double elapsed = Duration.between(lastUpdate, Instant.now()).toSeconds();
        return position + elapsed;
    }
}
