package org.kirya343.security.internal.services;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.security.api.SecurityApi;
import org.kirya343.security.internal.jwt.JwtService;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SecurityApiImpl implements SecurityApi {

    private final JwtService jwtService;
}
