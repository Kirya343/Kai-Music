package org.kirya343.playlist.internal.datasource.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.kirya343.common.config.datasource.Constants;
import org.kirya343.playlist.api.enums.PlaylistType;
import org.kirya343.playlist.api.model.Playlist;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@NoArgsConstructor
@Table(name = "playlist")
public class PlaylistModel implements Playlist {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 6)
    private String code = NanoIdUtils.randomNanoId(
        NanoIdUtils.DEFAULT_NUMBER_GENERATOR,
        Constants.ALPHANUMERIC,
        6
    );

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    private Long position;

    @Setter
    private String title;

    @OneToMany(mappedBy = "playlist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QueueItemModel> queue = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private PlaylistType type;

    private Long sourcePlaylistId;

    @CreationTimestamp
    private Instant createdAt;

    @OneToMany(mappedBy = "playlist", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SavedPlaylistModel> savedBy = new HashSet<>();    

    @Setter
    @Column(nullable = false)
    private boolean isPublic = false;

    public PlaylistModel(String title, Long ownerId) {
        this.title = title;
        this.ownerId = ownerId;
        this.type = PlaylistType.PLAYBACK_QUEUE;
    }

    public PlaylistModel(String title, Long ownerId, PlaylistType type) {
        this.title = title;
        this.ownerId = ownerId;
        this.type = type;
    }

    public PlaylistModel(String title, PlaylistType type) {
        this.title = title;
        this.type = type;
    }

    public static PlaylistModel forPlaybackState(String targetName) {
        return new PlaylistModel(
            targetName + " state-playlist", 
            PlaylistType.PLAYBACK_QUEUE
        );
    }
}
