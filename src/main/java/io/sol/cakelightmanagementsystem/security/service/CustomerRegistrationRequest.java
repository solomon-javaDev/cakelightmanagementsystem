package io.sol.cakelightmanagementsystem.security.service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Service;

public record CustomerRegistrationRequest (
            @NotBlank
            String name,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 10) String password
    ) {

}
