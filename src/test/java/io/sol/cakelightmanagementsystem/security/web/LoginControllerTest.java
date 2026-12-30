package io.sol.cakelightmanagementsystem.security.web;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginControllerTest {

    @Test
    void shouldShowLoginFeedbackFromSecurityRedirects() {
        ExtendedModelMap model = new ExtendedModelMap();

        String view = new LoginController().login(true, true, model);

        assertEquals("veriport/login", view);
        assertTrue((Boolean) model.getAttribute("loginError"));
        assertTrue((Boolean) model.getAttribute("loggedOut"));
    }

    @Test
    void shouldHideFeedbackOnInitialLoginPage() {
        ExtendedModelMap model = new ExtendedModelMap();

        new LoginController().login(false, false, model);

        assertFalse((Boolean) model.getAttribute("loginError"));
        assertFalse((Boolean) model.getAttribute("loggedOut"));
    }
}
