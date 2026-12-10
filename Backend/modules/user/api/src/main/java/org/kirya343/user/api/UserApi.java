package org.kirya343.user.api;

import org.kirya343.user.api.model.User;

public interface UserApi {
    
    User findById(Long userId);
}
