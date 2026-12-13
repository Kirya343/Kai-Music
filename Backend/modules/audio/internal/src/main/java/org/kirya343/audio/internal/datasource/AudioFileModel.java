package org.kirya343.audio.internal.datasource;

import org.kirya343.audio.api.model.AudioFile;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "audio_file")
public class AudioFileModel implements AudioFile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  
    private String name;

    private String path;
    private String format;

    @Setter
    private String title;
    @Setter
    private String artist;
    @Setter
    private String album;

    @Setter
    private Long duration;

    @Setter
    private String coverUrl;

    private Integer chunks;

    @Column(name = "user_id")
    private Long ownerId;

    public AudioFileModel(
            String name, 
            String path, 
            String format, 
            Long ownerId,
            String title, 
            String artist, 
            String album, 
            String coverUrl,
            Long duration,
            Integer chunks
        ) {
        this.name = name;
        this.path = path;
        this.format = format;
        this.ownerId = ownerId;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.coverUrl = coverUrl;
        this.duration = duration;
        this.chunks = chunks;
    }
}
