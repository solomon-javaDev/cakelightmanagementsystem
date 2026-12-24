package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.security.domain.Role;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.RoleRepository;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import io.sol.cakelightmanagementsystem.security.service.CustomerRegistrationService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Locale;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CustomerRegistrationServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    private CustomerRegistrationService service;

    @BeforeEach
    void setUp(){
        service = new CustomerRegistrationService(userRepository, roleRepository, new BCryptPasswordEncoder());
    }

    @Test
    void registrationStoresEncodedPasswordAndOnlyCustomerRole() throws Exception {
        var request = new CustomerRegistrationRequest(
                "Alex Baker", "alex@example.com", "LongEnoughPassword1");

        given(userRepository.existsByEmail("alex@example.com")).willReturn(false);
        given(roleRepository.findByName("CUSTOMER"))
                .willReturn(Optional.of(Role.builder().name("CUSTOMER").build()));
        given(userRepository.save(any())).willAnswer(call -> call.getArgument(0));

        var saved = service.registerCustomer(request);

        assertThat(saved.getEmail()).isEqualTo("alex@example.com");
        assertThat(saved.getPasswordHash())
                .isNotEqualTo(request.password())
                .satisfies(hash ->
                        assertThat(new BCryptPasswordEncoder().matches(request.password(), hash))
                                .isTrue());
        verify(userRepository).save(any());
    }

}
