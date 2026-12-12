package org.kirya343.authorization.internal.service;

import java.util.Set;

import org.kirya343.authorization.api.AuthorizationApi;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorizationApiImpl implements AuthorizationApi {

    private final UserAuthDataService userAuthDataService;
    private final UserPermissionsService userPermissionsService;
    
    public UserAuthData loadAuthDataByApiKey(String apiKey) {
        return userAuthDataService.load(apiKey);
    }

    public Set<String> getUserPermissions(Long userId) {
        return userPermissionsService.getUserPermissions(userId);
    }
}

