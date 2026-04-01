package com.pbs.helper;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.pbs.bussiness.bean.UserRegisteredEvent;

@Component
public class UserEventListener {

    @EventListener
	//@TransactionalEventListener -> Use transactional event listener so email triggers only after DB commit
    public void sendWelcomeEmail(UserRegisteredEvent event) {

        System.out.println(
            "Sending welcome email to " + event.getEmail()
        );

        // emailService.sendWelcome(event.getEmail());
    }
    
    /*
     * simillarly, we can create many events in the same class.
    @EventListener
    public void handlePasswordReset(PasswordResetEvent event) {
        System.out.println("Send reset email");
    }
    */
}