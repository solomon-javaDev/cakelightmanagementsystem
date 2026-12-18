package io.sol.cakelightmanagementsystem.security.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

/**
 * This class listens for the logins and logouts onto the system
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AuthenticationEventsListener {

    private final LoginLockoutService loginLockoutService;

    @EventListener
    public void onFailure(AuthenticationFailureBadCredentialsEvent event) {
        Object principal = event.getAuthentication().getPrincipal();
        if (principal instanceof String email) {
            loginLockoutService.recordLoginFailure(email);
        }
    }

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event) {
        Object principal = event.getAuthentication().getPrincipal();
        if (principal instanceof CustomUserDetails userDetails) {
            loginLockoutService.recordLoginSuccess(userDetails.getUsername());
        } else if (principal instanceof String email) {
            loginLockoutService.recordLoginSuccess(email);
        }
    }
}
