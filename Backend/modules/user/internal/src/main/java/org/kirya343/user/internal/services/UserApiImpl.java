package org.kirya343.user.internal.services;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.kirya343.user.api.UserApi;
import org.kirya343.user.api.dto.PublicUserDTO;
import org.kirya343.user.api.model.User;
import org.kirya343.user.internal.datasource.UserModel;
import org.kirya343.user.internal.datasource.UserRepository;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserApiImpl implements UserApi {
    
    private final UserRepository userRepository;
    private final UserCommandService userCommandService;

    public Optional<User> findById(Long userId) {
        return userRepository.findById(userId).map(User.class::cast);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email).map(User.class::cast);
    }

    public Optional<User> findByApiKey(String apiKey) {
        return userRepository.findByApiKey(apiKey).map(User.class::cast);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public boolean authenticate(User user, String rawPassword) {
        UserModel userModel = (UserModel) user;
        return userCommandService.authenticate(userModel, rawPassword);
    }

    public User registerLocal(String email, String name, String password, HttpServletRequest request) {
        return userCommandService.registerLocal(email, name, password, request);
    }

    public Map<Long, PublicUserDTO> getShortUsers(Collection<Long> userIds) {
        List<UserModel> users = userRepository.findAllById(userIds);

        Map<Long, PublicUserDTO> usersMap = users.stream()
            .collect(Collectors.toMap(
                User::getId,
                PublicUserDTO::ofModel
            ));

        return usersMap;
    }
}
