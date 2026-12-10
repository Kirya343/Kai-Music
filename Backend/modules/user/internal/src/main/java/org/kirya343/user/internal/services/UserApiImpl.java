package org.kirya343.user.internal.services;

import org.kirya343.user.api.UserApi;
import org.kirya343.user.api.model.User;
import org.kirya343.user.internal.datasource.UserRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserApiImpl implements UserApi {
    
    private final UserRepository userRepository;

    public User findById(Long userId) {
        return userRepository.findById(userId).orElseThrow();
    }
}
