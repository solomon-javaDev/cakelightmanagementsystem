package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.domain.UserStatus;
import io.sol.cakelightmanagementsystem.security.repository.RoleRepository;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Set;

@Service
public class CustomerRegistrationService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public CustomerRegistrationService(UserRepository userRepository, RoleRepository roleRepository,  PasswordEncoder passwordEncoder) {

        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    User registerCustomer(CustomerRegistrationRequest registrationRequest) throws Exception {
        String email = registrationRequest.email().trim().toLowerCase(Locale.ROOT);

        if(userRepository.existsByEmail(email)){
            throw new Exception();
        }

        var customerRole = roleRepository.findByName("CUSTOMER").orElseThrow(
                ()-> new IllegalStateException("Customer with role not configured.")
        );

        User build = User.builder()
                .fullName(registrationRequest.name().trim().toLowerCase(Locale.ROOT))
                .email(email)
                .passwordHash(passwordEncoder.encode(registrationRequest.password()))
                .status(UserStatus.ACTIVE)
                .roles(Set.of(customerRole))
                .build();

        return userRepository.save(build);
    }
}
