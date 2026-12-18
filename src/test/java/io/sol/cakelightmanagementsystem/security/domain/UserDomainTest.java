package io.sol.cakelightmanagementsystem.security.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;

class UserDomainTest {

    @Test
    @DisplayName("Should correctly record failed login attempts and trigger lockout at threshold")
    void shouldRecordFailedLoginsAndLockout() {
        User user = User.builder()
                .fullName("Test Baker")
                .email("baker@cakelight.com")
                .passwordHash("hashed")
                .build();

        Instant now = Instant.now();

        // 4 failed attempts should not lock
        for (int i = 0; i < 4; i++) {
            user.recordFailedLogin(now, 5, 15);
            assertThat(user.isAccountLocked(now)).isFalse();
        }
        assertThat(user.getFailedLogins()).isEqualTo(4);

        // 5th failed attempt should lock for 15 minutes
        user.recordFailedLogin(now, 5, 15);
        assertThat(user.getFailedLogins()).isEqualTo(5);
        assertThat(user.getLockedUntil()).isEqualTo(now.plus(15, ChronoUnit.MINUTES));
        assertThat(user.isAccountLocked(now)).isTrue();
        assertThat(user.isAccountLocked(now.plus(16, ChronoUnit.MINUTES))).isFalse();

        // Reset failed logins
        user.resetFailedLogins();
        assertThat(user.getFailedLogins()).isZero();
        assertThat(user.getLockedUntil()).isNull();
        assertThat(user.isAccountLocked(now)).isFalse();
    }

    @Test
    @DisplayName("Should treat UserStatus.LOCKED as locked regardless of timestamp")
    void shouldBeLockedWhenStatusIsLocked() {
        User user = User.builder()
                .fullName("Deactivated Staff")
                .email("staff@cakelight.com")
                .passwordHash("hashed")
                .status(UserStatus.LOCKED)
                .build();

        assertThat(user.isAccountLocked(Instant.now())).isTrue();
    }
}
