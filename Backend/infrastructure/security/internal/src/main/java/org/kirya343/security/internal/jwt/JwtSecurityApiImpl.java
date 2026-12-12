package org.kirya343.security.internal.jwt;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.security.api.JwtSecurityApi;
import org.springframework.stereotype.Service;

import com.nimbusds.jose.JOSEException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JwtSecurityApiImpl implements JwtSecurityApi {

    private final JwtService jwtService;
    private final JwtIssuer jwtIssuer;

    public boolean isTokenOld(String token) {
        return jwtService.isTokenOld(token);
    }

    public Long validateAndGetUserId(String token) {
        return jwtService.validateAndGetUserId(token);
    }

    public String issueAccessToken(UserAuthData authData) throws JOSEException {
        return jwtIssuer.issueAccessToken(authData);
    }

    public String issueRefreshToken(UserAuthData authData) throws JOSEException {
        return jwtIssuer.issueRefreshToken(authData);
    }
}
