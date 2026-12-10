package org.kirya343.playlist.datasource.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.kirya343.user.internal.datasource.UserModel;
import org.kirya343.common.config.datasource.Constants;
import org.kirya343.playlist.enums.PlaylistType;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@NoArgsConstructor
public class Playlist {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 6)
    private String code = NanoIdUtils.randomNanoId(
        NanoIdUtils.DEFAULT_NUMBER_GENERATOR,
        Constants.ALPHANUMERIC,
        6
    );
    
    @ManyToOne
    private UserModel owner;

    private Long position;

    @Setter
    private String title;

    @OneToMany(mappedBy = "playlist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QueueItem> queue = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private PlaylistType type;

    private Long sourcePlaylistId;

    @CreationTimestamp
    private Instant createdAt;

    @OneToMany(mappedBy = "playlist", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SavedPlaylist> savedBy = new HashSet<>();    

    @Setter
    @Column(nullable = false)
    private boolean isPublic = false;

    public Playlist(String title, UserModel owner) {
        this.title = title;
        this.owner = owner;
        this.type = PlaylistType.PLAYBACK_QUEUE;
    }

    public Playlist(String title, UserModel owner, PlaylistType type) {
        this.title = title;
        this.owner = owner;
        this.type = type;
    }

    public Playlist(String title, PlaylistType type) {
        this.title = title;
        this.type = type;
    }
}
