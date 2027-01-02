package io.sol.cakelightmanagementsystem.config;

import io.sol.cakelightmanagementsystem.security.domain.Role;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.RoleRepository;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashSet;
import java.util.Set;

@Component
@RequestMapping
public class DataSeeder implements ApplicationRunner {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @Value("${APP_INITIAL_OWNER_EMAIL:}")
    private String email;

    @Value("${APP_INITIAL_OWNER_NAME}")
    private String fullName;

    @Value("${APP_INITIAL_OWNER_PASSWORD:}")
    private String password;

    public DataSeeder(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        if(email.isEmpty() || password.isEmpty()) {
            return;
        }else if(userRepository.findByEmail(email).isPresent()) {
            return;
        }


        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setFullName(fullName);
        user.setRoles(new HashSet<Role>(
                Set.of(
                        roleRepository.findByName("OWNER").orElseThrow()
                )
        ));
        userRepository.save(user);
    }
}
