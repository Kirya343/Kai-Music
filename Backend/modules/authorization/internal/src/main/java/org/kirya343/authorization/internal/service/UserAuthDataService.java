package org.kirya343.authorization.internal.service;

import java.util.Objects;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.user.api.UserApi;
import org.kirya343.user.api.model.User;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAuthDataService {

    private final UserApi userApi;

    @Transactional(readOnly = true)
    public UserAuthData load(@NonNull Long userId) {

        User user = userApi.findById(userId).orElseThrow();

        return new UserAuthData(
            Objects.requireNonNull(user.getId()),
            Objects.requireNonNull(user.getSub()),
            user.getName(),
            Objects.requireNonNull(user.getStatus())
        );
    }

    @Transactional(readOnly = true)
    public UserAuthData load(@NonNull String apiKey) {

        User user = userApi.findByApiKey(apiKey).orElseThrow(
            () -> new EntityNotFoundException("Пользователь не найден"));

        return new UserAuthData(
            user.getId(),
            user.getSub(),
            user.getName(),
            user.getStatus()
        );
    }

    public User parse(UserAuthData authData) {
        return userApi.findById(authData.id()).orElse(null);
    }
}