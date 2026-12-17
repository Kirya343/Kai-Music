package org.kirya343.authorization.internal.service;

import java.util.List;
import java.util.Set;

import org.kirya343.authorization.internal.datasource.model.Permission;
import org.kirya343.authorization.internal.datasource.model.Role;
import org.kirya343.authorization.internal.datasource.repository.PermissionRepository;
import org.kirya343.authorization.internal.datasource.repository.RoleRepository;
import org.kirya343.authorization.internal.dto.PermissionDTO;
import org.kirya343.authorization.internal.dto.RoleDTO;
import org.kirya343.authorization.internal.service.PermissionQueryService;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionQueryService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public List<RoleDTO> getAllRoleDtos() {
        List<Role> roles = roleRepository.findAll();
        return RoleDTO.ofList(roles);
    }

    public List<PermissionDTO> getAllPermissionDtos() {
        List<Permission> perms = permissionRepository.findAll();
        return PermissionDTO.ofList(perms);
    }

    public List<PermissionDTO> getPermissionDtosByRole(String roleId) {
        Role role = roleRepository.findById(roleId).orElseThrow();
        Set<Permission> perms = role.getPermissions();

        return PermissionDTO.ofList(perms);
    }
}

