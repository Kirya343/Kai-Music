package org.kirya343.user.internal.controller;

import org.kirya343.user.internal.services.UserQueryService;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.security.api.annotations.controllers.Authenticated;
import org.kirya343.security.api.annotations.parameters.AuthUser;
import org.kirya343.user.internal.dto.UserDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UsersController {

    private final UserQueryService userQueryService;

    @GetMapping("/current")
    @Authenticated //@PreAuthorize("hasAuthority('GET_CURRENT_USER')")
    public UserDTO getCurrentUser(@AuthUser UserAuthData authData) {
        return userQueryService.getCurrentUser(authData);
    }
}