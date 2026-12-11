package org.kirya343.authorization.internal.eventhandlers;

import org.kirya343.user.api.event.UserCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import lombok.val;

@Component
public class AuthorizationEventHandler {
    
    @EventListener
    public void userCreated(UserCreatedEvent event) {
        
    }
}
