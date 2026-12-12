package org.kirya343.security.api;

import org.kirya343.authorization.api.dto.UserAuthData;

import com.nimbusds.jose.JOSEException;

public interface JwtSecurityApi {

    boolean isTokenOld(String token);

    Long validateAndGetUserId(String token);

    String issueAccessToken(UserAuthData authData) throws JOSEException;

    String issueRefreshToken(UserAuthData authData) throws JOSEException;
}
