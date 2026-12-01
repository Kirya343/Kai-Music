package org.kirya343.playback.core.infrastructure.persistence.repository;

import org.kirya343.playback.core.infrastructure.persistence.entity.UserPlayback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPlaybackRepository extends JpaRepository<UserPlayback, Long> {
    
}
