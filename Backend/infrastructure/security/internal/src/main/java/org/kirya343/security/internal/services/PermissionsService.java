package org.kirya343.security.internal.services;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import org.kirya343.authorization.internal.datasource.model.Permission;
import org.kirya343.authorization.internal.datasource.model.Role;
import org.kirya343.authorization.internal.datasource.repository.RoleRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.lang.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionsService {

    private final RoleRepository roleRepository;

    @Cacheable(
        value = "user-permissions",
        key = "#userId"
    )
    public Collection<GrantedAuthority> getUserPermissions(@NonNull Long userId) {

        Set<Role> roles = roleRepository.findRolesWithPermissionsByUserId(userId);

        Set<GrantedAuthority> authorities = new HashSet<>();

        // permissions
        roles.stream()
            .filter(role -> role.getPermissions() != null)
            .flatMap(role -> role.getPermissions().stream())
            .map(Permission::getId)
            .map(SimpleGrantedAuthority::new)
            .forEach(authorities::add);

        // roles with ROLE_
        roles.stream()
            .map(Role::getId)
            .map(roleId -> "ROLE_" + roleId)
            .map(SimpleGrantedAuthority::new)
            .forEach(authorities::add);

        return authorities;
    }
}