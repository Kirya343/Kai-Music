package org.kirya343.user.api;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

import org.kirya343.user.api.dto.ShortUserDTO;
import org.kirya343.user.api.model.User;

import jakarta.servlet.http.HttpServletRequest;

public interface UserApi {
    
    Optional<User> findById(Long userId);
    
    Optional<User> findByEmail(String email);

    Optional<User> findByApiKey(String apiKey);

    boolean existsByEmail(String email);

    boolean authenticate(User user, String rawPassword);

    User registerLocal(String email, String name, String password, HttpServletRequest request);

    Map<Long, ShortUserDTO> getShortUsers(Collection<Long> userIds);
}
