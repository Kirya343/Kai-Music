package org.kirya343.authorization.internal.service;

import java.util.HashSet;
import java.util.Set;

import org.kirya343.authorization.internal.datasource.model.Permission;
import org.kirya343.authorization.internal.datasource.model.Role;
import org.kirya343.authorization.internal.datasource.repository.RoleRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserPermissionsService {

    private final RoleRepository roleRepository;

    @Transactional(readOnly = true)
    @Cacheable(
        value = "user-permissions",
        key = "#userId"
    )
    public Set<String> getUserPermissions(Long userId) {
        Set<Role> roles = roleRepository.findRolesWithPermissionsByUserId(userId);

        Set<String> permissions = new HashSet<>();

        roles.stream()
            .filter(role -> role.getPermissions() != null)
            .flatMap(role -> role.getPermissions().stream())
            .map(Permission::getId)
            .forEach(permissions::add);

        roles.stream()
            .map(Role::getId)
            .map(roleId -> "ROLE_" + roleId)
            .forEach(permissions::add);

        return permissions;
    }
}