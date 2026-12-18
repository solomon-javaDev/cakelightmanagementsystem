package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.domain.Permission;
import io.sol.cakelightmanagementsystem.security.domain.Role;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.domain.UserStatus;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService userDetailsService;

    @Test
    @DisplayName("Should map multiple roles and granular permissions to GrantedAuthorities correctly")
    void shouldMapRolesAndPermissionsToAuthorities() {
        // Arrange
        Permission pView = Permission.builder().name("PRODUCT_VIEW").build();
        Permission pEdit = Permission.builder().name("PRODUCT_EDIT").build();
        Permission pOrder = Permission.builder().name("ORDER_CREATE").build();

        Role managerRole = Role.builder()
                .name("MANAGER")
                .permissions(Set.of(pView, pEdit))
                .build();

        Role salesRole = Role.builder()
                .name("SALES")
                .permissions(Set.of(pView, pOrder))
                .build();

        User user = User.builder()
                .id(1L)
                .fullName("Sarah Staff")
                .email("sarah@cakelight.com")
                .passwordHash("$2a$12$somehash")
                .status(UserStatus.ACTIVE)
                .roles(Set.of(managerRole, salesRole))
                .build();

        given(userRepository.findByEmailWithRolesAndPermissions("sarah@cakelight.com"))
                .willReturn(Optional.of(user));

        // Act
        UserDetails userDetails = userDetailsService.loadUserByUsername("sarah@cakelight.com");

        // Assert
        assertThat(userDetails).isNotNull();
        assertThat(userDetails.getUsername()).isEqualTo("sarah@cakelight.com");
        assertThat(userDetails.getPassword()).isEqualTo("$2a$12$somehash");
        assertThat(userDetails.isEnabled()).isTrue();
        assertThat(userDetails.isAccountNonLocked()).isTrue();

        Set<String> authorityNames = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        // Role authorities
        assertThat(authorityNames).contains("ROLE_MANAGER", "ROLE_SALES");

        // Granular permissions mapped from both roles
        assertThat(authorityNames).contains("PRODUCT_VIEW", "PRODUCT_EDIT", "ORDER_CREATE");
    }

    @Test
    @DisplayName("Should throw UsernameNotFoundException when user is not found")
    void shouldThrowExceptionWhenUserNotFound() {
        given(userRepository.findByEmailWithRolesAndPermissions("unknown@cakelight.com"))
                .willReturn(Optional.empty());

        assertThatThrownBy(() -> userDetailsService.loadUserByUsername("unknown@cakelight.com"))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessageContaining("unknown@cakelight.com");
    }

    @Test
    @DisplayName("CustomUserDetails should report locked status when lockedUntil is in future")
    void shouldReportLockedWhenLockedUntilInFuture() {
        User lockedUser = User.builder()
                .id(2L)
                .fullName("Locked User")
                .email("locked@cakelight.com")
                .passwordHash("hash")
                .status(UserStatus.ACTIVE)
                .lockedUntil(Instant.now().plus(10, ChronoUnit.MINUTES))
                .build();

        CustomUserDetails userDetails = new CustomUserDetails(lockedUser);

        assertThat(userDetails.isAccountNonLocked()).isFalse();
    }
}
