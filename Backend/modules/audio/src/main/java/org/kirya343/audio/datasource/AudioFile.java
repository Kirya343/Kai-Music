package org.kirya343.audio.datasource;

import org.kirya343.user.datasource.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor 
public class AudioFile {
    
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

    @ManyToOne
    private User owner;
}
