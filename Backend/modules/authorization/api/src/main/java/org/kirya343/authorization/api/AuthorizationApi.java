package org.kirya343.authorization.api;

import java.util.Set;

import org.kirya343.authorization.api.dto.UserAuthData;

public interface AuthorizationApi {
    
    UserAuthData loadAuthDataByApiKey(String apiKey);

    Set<String> getUserPermissions(Long userId);
}
