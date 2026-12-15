package org.kirya343.security.internal.websocket;

import java.lang.reflect.Method;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.kirya343.security.internal.services.ControllerAuthorizationService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Aspect
@Component
@RequiredArgsConstructor
public class AuthorizationAspect {

    private final ControllerAuthorizationService authorizationService;

    @Around(
        "@annotation(org.kirya343.security.api.annotations.controllers.PublicEndpoint) || " +
        "@annotation(org.kirya343.security.api.annotations.controllers.Authenticated) || " +
        "@annotation(org.kirya343.security.api.annotations.controllers.RequiredPermission) || " +
        "@annotation(org.kirya343.security.api.annotations.controllers.RequiredRole)"
    )
    public Object authorize(
        ProceedingJoinPoint joinPoint
    ) throws Throwable {

        MethodSignature signature =
            (MethodSignature) joinPoint.getSignature();

        Method method = signature.getMethod();

        Authentication authentication =
            SecurityContextHolder
                .getContext()
                .getAuthentication();

        authorizationService.authorize(
            method,
            authentication
        );

        return joinPoint.proceed();
    }
}
