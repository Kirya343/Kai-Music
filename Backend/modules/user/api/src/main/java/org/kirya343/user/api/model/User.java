package org.kirya343.user.api.model;

import java.time.Instant;
import java.util.Set;

import org.kirya343.permission.datasource.model.Role;
import org.kirya343.security.api.enums.AuthProvider;
import org.kirya343.security.api.enums.UserStatus;

public interface User {

    Long getId();

    String getSub();

    String getName();
    void setName(String name);

    String getEmail();
    void setEmail(String email);

    Set<Role> getRoles();
    void setRoles(Set<Role> roles);

    String getAvatarUrl();
    void setAvatarUrl(String avatarUrl);

    String getPasswordHash();
    void setPasswordHash(String passwordHash);

    String getApiKey();

    UserStatus getStatus();
    void setStatus(UserStatus status);

    Instant getCreatedAt();

    Set<AuthProvider> getProviders();

    boolean isNew();
    void setNew(boolean isNew);
}