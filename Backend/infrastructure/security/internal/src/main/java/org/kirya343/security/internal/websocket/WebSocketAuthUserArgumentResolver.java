package org.kirya343.security.internal.websocket;

import java.util.Optional;

import org.springframework.internal.MethodParameter;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.invocation.HandlerMethodArgumentResolver;
import org.springframework.security.internal.Authentication;
import org.springframework.security.internal.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import org.kirya343.security.api.annotations.parameters.AuthUser;
import org.kirya343.security.api.annotations.parameters.OptionalAuthUser;
import org.kirya343.security.api.dto.UserAuthData;
import org.kirya343.security.internal.jwt.UserJwtAuthenticationToken;

@Component
public class WebSocketAuthUserArgumentResolver
        implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(AuthUser.class)
                || parameter.hasParameterAnnotation(OptionalAuthUser.class);
    }

    @Override
    public Object resolveArgument(
            MethodParameter parameter,
            Message<?> message
    ) {
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        UserAuthData user = null;

        if (authentication instanceof UserJwtAuthenticationToken token) {
            user = (UserAuthData) token.getPrincipal();
        }

        if (parameter.hasParameterAnnotation(OptionalAuthUser.class)) {
            return Optional.ofNullable(user);
        }

        return user;
    }
}