package org.kirya343.playlist.internal.datasource.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.kirya343.audio.datasource.AudioFile;
import org.kirya343.playlist.api.model.QueueItem;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Table(
    name = "queue_items",
    indexes = {
        @Index(name = "idx_playlist_position", columnList = "playlist_id, position")
    },
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_playlist_audio",
            columnNames = {"playlist_id", "audio_id"}
        )
    }
)
@NoArgsConstructor
public class QueueItemModel implements QueueItem {

    public QueueItemModel(Playlist playlist, AudioFile audio, Long position, Long addedBy) {
        this.playlist = playlist;
        this.audio = audio;
        this.position = position;
        this.addedBy = addedBy;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Playlist playlist;

    @ManyToOne(optional = false)
    private AudioFile audio;

    @Setter
    @Column(nullable = false)
    private Long position;

    @Column(name = "added_by", nullable = false)
    private Long addedBy;

    @CreationTimestamp
    private Instant createdAt = Instant.now();
}
