package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LoginLockoutServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private LoginLockoutService loginLockoutService;

    @Test
    @DisplayName("Should increment failed logins and save user on failure")
    void shouldIncrementFailedLogins() {
        User user = User.builder()
                .email("baker@cakelight.com")
                .failedLogins(2)
                .build();

        given(userRepository.findByEmail("baker@cakelight.com")).willReturn(Optional.of(user));

        loginLockoutService.recordLoginFailure("baker@cakelight.com");

        assertThat(user.getFailedLogins()).isEqualTo(3);
        verify(userRepository).save(user);
    }

    @Test
    @DisplayName("Should reset failed logins and lockedUntil on successful login")
    void shouldResetFailedLoginsOnSuccess() {
        User user = User.builder()
                .email("baker@cakelight.com")
                .failedLogins(4)
                .build();

        given(userRepository.findByEmail("baker@cakelight.com")).willReturn(Optional.of(user));

        loginLockoutService.recordLoginSuccess("baker@cakelight.com");

        assertThat(user.getFailedLogins()).isZero();
        assertThat(user.getLockedUntil()).isNull();
        verify(userRepository).save(user);
    }

    @Test
    @DisplayName("Should start a fresh failure count after the lock expires")
    void shouldResetFailedCountAfterLockExpires() {
        User user = User.builder()
                .email("baker@cakelight.com")
                .failedLogins(LoginLockoutService.MAX_FAILED_ATTEMPTS)
                .lockedUntil(Instant.now().minusSeconds(1))
                .build();

        given(userRepository.findByEmail("baker@cakelight.com")).willReturn(Optional.of(user));

        loginLockoutService.recordLoginFailure("baker@cakelight.com");

        assertThat(user.getFailedLogins()).isEqualTo(1);
        assertThat(user.getLockedUntil()).isNull();
        verify(userRepository).save(user);
    }
}
