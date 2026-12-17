package org.kirya343.authorization.internal.service;

import org.kirya343.authorization.internal.datasource.model.Permission;
import org.kirya343.authorization.internal.datasource.model.Role;
import org.kirya343.authorization.internal.datasource.repository.PermissionRepository;
import org.kirya343.authorization.internal.datasource.repository.RoleRepository;
import org.kirya343.authorization.internal.service.PermissionCommandSevice;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionCommandSevice {
    
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Transactional
    public void updateRolePermission(String roleId, String permissionId, boolean enabled) {

        if (enabled) {
            roleRepository.addPermissionToRole(roleId, permissionId);
        } else {
            roleRepository.removePermissionFromRole(roleId, permissionId);
        }
    }

    public Role createRole(String roleId) {
        return roleRepository.save(new Role(roleId));
    }

    public Permission createPermisson(String permissionName) {
        Permission perm = new Permission(permissionName);
        return permissionRepository.save(perm);
    }
}

