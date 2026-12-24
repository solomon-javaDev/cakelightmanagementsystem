package io.sol.cakelightmanagementsystem.security.service;

import io.sol.cakelightmanagementsystem.OxbowCsrfFields;
import io.sol.cakelightmanagementsystem.OxbowPreviewController;
import io.sol.cakelightmanagementsystem.VeriportPreviewController;
import io.sol.cakelightmanagementsystem.catalogue.web.LoginController;
import io.sol.cakelightmanagementsystem.security.config.CustomAuthenticationSuccessHandler;
import io.sol.cakelightmanagementsystem.security.config.SecurityConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({
        OxbowPreviewController.class,
        VeriportPreviewController.class,
        LoginController.class
})
@Import({SecurityConfig.class, CustomAuthenticationSuccessHandler.class, OxbowCsrfFields.class})
public class PortalAccessTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    CustomUserDetailsService userDetails;

    @Test
    @DisplayName("Anonymous visitor to root / is directed to products page")
    void anonymousVisitorDirectedToProductsPage() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products/list"));
    }

    @Test
    @DisplayName("Anonymous visitor can open Oxbow public pages")
    void anonymousVisitorCanOpenOxbow() throws Exception {
        mvc.perform(get("/oxbow/"))
                .andExpect(status().isOk())
                .andExpect(view().name("oxbow/index"));
    }

    @Test
    @DisplayName("Anonymous visitor gets redirected to login when accessing veriport")
    void anonymousVisitorSentToLoginForVeriport() throws Exception {
        mvc.perform(get("/veriport/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @DisplayName("Unified login page renders for anonymous visitor")
    void unifiedLoginPageRenders() throws Exception {
        mvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("oxbow/sign-in"))
                .andExpect(model().attributeExists("model"));
    }

    @Test
    @DisplayName("Customer cannot access internal Veriport portal")
    @WithMockUser(roles = "CUSTOMER")
    void customerCannotOpenVeriport() throws Exception {
        mvc.perform(get("/veriport/"))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Staff member with OWNER role can open Veriport")
    void ownerCanOpenVeriport() throws Exception {
        mvc.perform(get("/veriport/").with(user("owner@cakelight.com").roles("OWNER")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/overview"));
    }

    @Test
    @DisplayName("Staff member with BAKER role can open Veriport")
    void bakerCanOpenVeriport() throws Exception {
        mvc.perform(get("/veriport/").with(user("baker@cakelight.com").roles("BAKER")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/overview"));
    }

    @Test
    @DisplayName("Staff member with SALES role can open Veriport")
    void salesCanOpenVeriport() throws Exception {
        mvc.perform(get("/veriport/").with(user("sales@cakelight.com").roles("SALES")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/overview"));
    }

    @Test
    @DisplayName("Staff member with INVENTORY role can open Veriport")
    void inventoryCanOpenVeriport() throws Exception {
        mvc.perform(get("/veriport/").with(user("inventory@cakelight.com").roles("INVENTORY")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/overview"));
    }

    @Test
    @DisplayName("Staff login redirect handler sends staff to veriport")
    void staffLoginRedirectsToVeriport() throws Exception {
        mvc.perform(post("/login")
                        .with(csrf())
                        .with(user("staff@cakelight.com").roles("OWNER")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/veriport/overview"));
    }

    @Test
    @DisplayName("Customer login redirect handler sends customer to oxbow orders")
    void customerLoginRedirectsToOxbowOrders() throws Exception {
        mvc.perform(post("/login")
                        .with(csrf())
                        .with(user("cust@cakelight.com").roles("CUSTOMER")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/oxbow/orders"));
    }
}
