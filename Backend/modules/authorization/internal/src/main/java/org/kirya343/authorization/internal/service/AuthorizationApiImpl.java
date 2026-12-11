package org.kirya343.authorization.internal.service;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.authorization.internal.service.UserAuthDataService;
import org.kirya343.security.api.SecurityApi;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorizationApiImpl implements AuthorizationApi {

    private final UserAuthDataService userAuthDataService;
    
    public UserAuthData loadAuthDataByApiKey(String apiKey) {
        return userAuthDataService.load(apiKey);
    }
}

