package org.kirya343.room.datasource;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.common.config.datasource.Constants;

import com.aventrix.jnanoid.jnanoid.NanoIdUtils;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@NoArgsConstructor
public class ListeningRoom {

    public ListeningRoom(UserAuthData owner) {
        this.ownerId = owner.id();
        this.title = owner.name() + "\'s room";
    }
    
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

    @Setter
    private String title;
    
    @CreationTimestamp
    private Instant createdAt;
}
