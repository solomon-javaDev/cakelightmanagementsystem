package io.sol.cakelightmanagementsystem.security;

import io.sol.cakelightmanagementsystem.security.config.RoleAwareAuthenticationSuccessHandler;
import io.sol.cakelightmanagementsystem.security.config.SecurityConfig;
import io.sol.cakelightmanagementsystem.security.service.CustomUserDetailsService;
import io.sol.cakelightmanagementsystem.security.web.LoginController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LoginController.class)
@Import({SecurityConfig.class, RoleAwareAuthenticationSuccessHandler.class})
class LoginAuthenticationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @MockitoBean
    private CustomUserDetailsService userDetailsService;

    @Test
    void shouldRedirectStaffWithOrderAccessToOrdersAfterAuthentication() throws Exception {
        given(userDetailsService.loadUserByUsername("manager@cakelight.com"))
                .willReturn(User.withUsername("manager@cakelight.com")
                        .password(passwordEncoder.encode("Correct-Horse-42!"))
                        .authorities("ROLE_MANAGER", "ORDER_VIEW_ALL")
                        .build());

        mockMvc.perform(post("/login")
                        .param("email", "manager@cakelight.com")
                        .param("password", "Correct-Horse-42!")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/orders"));
    }

    @Test
    void shouldRedirectAuthenticatedRoleWithoutOrderAccessToCatalogue() throws Exception {
        given(userDetailsService.loadUserByUsername("inventory@cakelight.com"))
                .willReturn(User.withUsername("inventory@cakelight.com")
                        .password(passwordEncoder.encode("Correct-Horse-42!"))
                        .authorities("ROLE_INVENTORY", "STOCK_VIEW")
                        .build());

        mockMvc.perform(post("/login")
                        .param("email", "inventory@cakelight.com")
                        .param("password", "Correct-Horse-42!")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products/list"));
    }

    @Test
    void shouldRejectInvalidPassword() throws Exception {
        given(userDetailsService.loadUserByUsername("manager@cakelight.com"))
                .willReturn(User.withUsername("manager@cakelight.com")
                        .password(passwordEncoder.encode("Correct-Horse-42!"))
                        .authorities("ROLE_MANAGER", "ORDER_VIEW_ALL")
                        .build());

        mockMvc.perform(post("/login")
                        .param("email", "manager@cakelight.com")
                        .param("password", "wrong")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error=true"));
    }

    @Test
    void shouldInvalidateSessionAndRedirectToLoginOnLogout() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/logout")
                        .session(session)
                        .with(user(User.withUsername("manager@cakelight.com")
                                .password("irrelevant")
                                .authorities("ROLE_MANAGER", "ORDER_VIEW_ALL")
                                .build()))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout=true"));

        assertTrue(session.isInvalid());
    }
}
