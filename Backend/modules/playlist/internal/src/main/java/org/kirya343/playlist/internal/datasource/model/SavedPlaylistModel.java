package org.kirya343.playlist.internal.datasource.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.api.model.SavedPlaylist;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(
    name = "saved_playlist",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"user_id", "playlist_id"}
    )
)
public class SavedPlaylistModel implements SavedPlaylist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Playlist playlist;

    @CreationTimestamp
    private Instant savedAt;

    public SavedPlaylistModel(Long userId, Playlist playlist) {
        this.userId = userId;
        this.playlist = playlist;
    }
}