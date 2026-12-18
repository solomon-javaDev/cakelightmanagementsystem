package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.domain.Role;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.domain.UserStatus;
import io.sol.cakelightmanagementsystem.security.repository.RoleRepository;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class OwnerAccountBootstrapper implements ApplicationRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap-owner.full-name:}")
    private String fullName;

    @Value("${app.bootstrap-owner.email:}")
    private String email;

    @Value("${app.bootstrap-owner.password:}")
    private String password;

    @Override
    public void run(ApplicationArguments args) {
        boolean hasEmail = email != null && !email.isBlank();
        boolean hasPassword = password != null && !password.isBlank();
        if (!hasEmail && !hasPassword) {
            log.warn("No initial OWNER account was configured; set APP_INITIAL_OWNER_EMAIL and APP_INITIAL_OWNER_PASSWORD to bootstrap one.");
            return;
        }
        if (!hasEmail || !hasPassword) {
            throw new IllegalStateException("Both APP_INITIAL_OWNER_EMAIL and APP_INITIAL_OWNER_PASSWORD must be configured.");
        }

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        if (userRepository.findByEmailWithRolesAndPermissions(normalizedEmail).isPresent()) {
            return;
        }

        Role ownerRole = roleRepository.findByName("OWNER")
                .orElseThrow(() -> new IllegalStateException("The OWNER role is missing from the database."));
        User owner = User.builder()
                .fullName(fullName == null || fullName.isBlank() ? "Bakery Owner" : fullName.trim())
                .email(normalizedEmail)
                .passwordHash(passwordEncoder.encode(password))
                .status(UserStatus.ACTIVE)
                .roles(Set.of(ownerRole))
                .build();
        userRepository.save(owner);
        log.info("Created the initial OWNER account for {}", normalizedEmail);
    }
}
