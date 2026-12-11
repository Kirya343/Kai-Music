package org.kirya343.authorization.internal.datasource.repository;

import java.util.Set;

import org.kirya343.authorization.internal.datasource.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface RoleRepository extends JpaRepository<Role, String> {

    @Query(value = """
        SELECT DISTINCT r.*
        FROM roles r
        JOIN users_roles ur ON ur.role_id = r.id
        LEFT JOIN roles_permissions rp ON rp.role_id = r.id
        LEFT JOIN permissions p ON p.id = rp.permission_id
        WHERE ur.user_id = :userId
        """, nativeQuery = true)
    Set<Role> findRolesWithPermissionsByUserId(@Param("userId") Long userId);
    
    @Modifying
    @Transactional
    @Query(value = """
        insert into role_permissions (role_id, permissions_id)
        values (:roleId, :permissionId)
        """,nativeQuery = true)
    void addPermissionToRole(
            @Param("roleId") String roleId,
            @Param("permissionId") String permissionId
    );

    @Modifying
    @Transactional
    @Query(value = """
        delete from role_permissions
        where role_id = :roleId and permissions_id = :permissionId
        """,
        nativeQuery = true)
    void removePermissionFromRole(
            @Param("roleId") String roleId,
            @Param("permissionId") String permissionId
    );

    @Modifying
    @Transactional
    @Query(value = """
            insert into user_roles (user_id, roles_id)
            values (:userId, :roleId)
        """,
        nativeQuery = true)
    void addRoleToUser(
            @Param("userId") Long userId,
            @Param("roleId") String roleId
    );

    @Modifying
    @Transactional
    @Query(value = """
            delete from user_roles
            where user_id = :userId and roles_id = :roleId
        """,
        nativeQuery = true)
    void removeRoleFromUser(
            @Param("userId") Long userId,
            @Param("roleId") String roleId
    );
}

