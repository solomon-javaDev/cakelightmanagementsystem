package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoginLockoutService {

    public static final int MAX_FAILED_ATTEMPTS = 5;
    public static final int LOCKOUT_DURATION_MINUTES = 15;

    private final UserRepository userRepository;

    @Transactional
    public void recordLoginFailure(String email) {
        userRepository.findByEmail(email).ifPresent(user -> {
            Instant now = Instant.now();
            user.recordFailedLogin(now, MAX_FAILED_ATTEMPTS, LOCKOUT_DURATION_MINUTES);
            userRepository.save(user);
            log.warn("Recorded failed login for user: {}. Current failed attempts: {}, lockedUntil: {}",
                    email, user.getFailedLogins(), user.getLockedUntil());
        });
    }

    @Transactional
    public void recordLoginSuccess(String email) {
        userRepository.findByEmail(email).ifPresent(user -> {
            if (user.getFailedLogins() > 0 || user.getLockedUntil() != null) {
                user.resetFailedLogins();
                userRepository.save(user);
                log.info("Reset failed login attempts for user: {}", email);
            }
        });
    }

    @Transactional(readOnly = true)
    public boolean isAccountLocked(String email) {
        return userRepository.findByEmail(email)
                .map(user -> user.isAccountLocked(Instant.now()))
                .orElse(false);
    }
}
