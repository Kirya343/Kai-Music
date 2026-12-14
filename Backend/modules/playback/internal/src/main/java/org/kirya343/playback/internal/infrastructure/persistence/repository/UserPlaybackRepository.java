package org.kirya343.playback.internal.infrastructure.persistence.repository;

import org.kirya343.playback.internal.infrastructure.persistence.entity.UserPlayback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPlaybackRepository extends JpaRepository<UserPlayback, Long> {
    
    
}
