package io.sol.cakelightmanagementsystem.security.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RoleAwareAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final SavedRequestAwareAuthenticationSuccessHandler delegate =
            new SavedRequestAwareAuthenticationSuccessHandler();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        boolean canViewOrders = authentication.getAuthorities().stream()
                .anyMatch(authority -> "ORDER_VIEW_ALL".equals(authority.getAuthority()));
        delegate.setDefaultTargetUrl(canViewOrders ? "/orders" : "/products/list");
        delegate.onAuthenticationSuccess(request, response, authentication);
    }
}
