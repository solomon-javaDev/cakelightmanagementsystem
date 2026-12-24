package io.sol.cakelightmanagementsystem.security.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private static final Set<String> STAFF_ROLES = Set.of(
            "ROLE_OWNER",
            "ROLE_BAKER",
            "ROLE_INVENTORY",
            "ROLE_SALES",
            "ROLE_MANAGER"
    );

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        Set<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        boolean isStaff = roles.stream().anyMatch(STAFF_ROLES::contains);

        if (isStaff) {
            response.sendRedirect("/veriport/overview");
        } else if (roles.contains("ROLE_CUSTOMER")) {
            response.sendRedirect("/oxbow/orders");
        } else {
            response.sendRedirect("/products/list");
        }
    }
}
