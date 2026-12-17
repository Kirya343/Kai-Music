package org.kirya343.security.internal.services;

import java.util.Collection;

import org.kirya343.authorization.api.AuthorizationApi;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionsService {

    private final AuthorizationApi authorizationApi;

    public Collection<GrantedAuthority> getAuthorities(Long userId) {
        return authorizationApi.getUserPermissions(userId)
            .stream()
            .<GrantedAuthority>map(SimpleGrantedAuthority::new)
            .toList();
    }
}