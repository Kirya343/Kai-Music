package org.kirya343.user.internal.services;

import java.util.List;

import org.kirya343.user.internal.services.UserQueryService;
import org.kirya343.user.internal.datasource.UserModel;
import org.kirya343.user.internal.datasource.UserRepository;
import org.kirya343.user.internal.dto.UserDTO;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.security.api.enums.UserStatus;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserQueryService {

    private final UserRepository userRepository;
    
    public List<UserModel> findAll() {
        return userRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public UserDTO getCurrentUser(UserAuthData authData) {
        UserModel user = userRepository.findById(authData.id()).orElseThrow();
        return UserDTO.ofModel(user);
    }

    public List<UserDTO> getRecentUsers(int count) {
        List<UserModel> users = userRepository
            .findAllByStatusOrderByCreatedAtDesc(
                PageRequest.of(0, count), 
                UserStatus.ACTIVE
            )
            .getContent();

        return UserDTO.ofList(users);
    }
}