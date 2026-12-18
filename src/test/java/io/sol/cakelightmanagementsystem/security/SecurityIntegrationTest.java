package io.sol.cakelightmanagementsystem.security;

import io.sol.cakelightmanagementsystem.security.domain.Permission;
import io.sol.cakelightmanagementsystem.security.domain.Role;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.domain.UserStatus;
import io.sol.cakelightmanagementsystem.security.repository.PermissionRepository;
import io.sol.cakelightmanagementsystem.security.repository.RoleRepository;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
@Transactional
class SecurityIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine");

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("Flyway V2 migration seeds roles and permissions correctly into DB")
    void shouldVerifyFlywaySeededRolesAndPermissions() {
        // OWNER role has all 18 permissions
        Optional<Role> ownerRoleOpt = roleRepository.findByNameWithPermissions("OWNER");
        assertThat(ownerRoleOpt).isPresent();
        Role ownerRole = ownerRoleOpt.get();
        assertThat(ownerRole.getPermissions()).hasSize(18);

        // BAKER role permissions check
        Optional<Role> bakerRoleOpt = roleRepository.findByNameWithPermissions("BAKER");
        assertThat(bakerRoleOpt).isPresent();
        Role bakerRole = bakerRoleOpt.get();
        assertThat(bakerRole.getPermissions())
                .extracting(Permission::getName)
                .containsExactlyInAnyOrder(
                        "PRODUCT_VIEW",
                        "PRODUCT_AVAILABILITY_UPDATE",
                        "ORDER_VIEW_ALL",
                        "ORDER_PROCESS",
                        "PRODUCTION_VIEW",
                        "PRODUCTION_UPDATE",
                        "STOCK_VIEW"
                );
    }

    @Test
    @DisplayName("Should persist user with multi-roles and retrieve with roles & permissions")
    void shouldPersistAndRetrieveUserWithMultiRoles() {
        Role bakerRole = roleRepository.findByName("BAKER").orElseThrow();
        Role salesRole = roleRepository.findByName("SALES").orElseThrow();

        String rawPassword = "SecurePassword123!";
        String encoded = passwordEncoder.encode(rawPassword);
        assertThat(passwordEncoder.matches(rawPassword, encoded)).isTrue();

        User user = User.builder()
                .fullName("John MultiRole")
                .email("john@cakelight.com")
                .passwordHash(encoded)
                .status(UserStatus.ACTIVE)
                .roles(Set.of(bakerRole, salesRole))
                .build();

        userRepository.saveAndFlush(user);

        Optional<User> retrieved = userRepository.findByEmailWithRolesAndPermissions("john@cakelight.com");
        assertThat(retrieved).isPresent();
        User found = retrieved.get();
        assertThat(found.getRoles()).hasSize(2);
        assertThat(found.getRoles()).extracting(Role::getName).containsExactlyInAnyOrder("BAKER", "SALES");
    }
}
