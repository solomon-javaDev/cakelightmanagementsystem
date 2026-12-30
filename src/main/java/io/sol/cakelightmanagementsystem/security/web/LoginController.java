package io.sol.cakelightmanagementsystem.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(@RequestParam(defaultValue = "false") boolean error,
                        @RequestParam(defaultValue = "false") boolean logout,
                        Model model) {
        model.addAttribute("loginError", error);
        model.addAttribute("loggedOut", logout);
        return "veriport/login";
    }
}
