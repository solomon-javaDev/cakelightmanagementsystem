package io.sol.cakelightmanagementsystem.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TemplatePageController {

    @GetMapping("/login")
    public String login() {
        return "redirect:/veriport/login";
    }

    @GetMapping("/register")
    public String register() {
        return "redirect:/veriport/register";
    }

    @GetMapping("/forgot-password")
    public String forgotPassword() {
        return "redirect:/veriport/forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetPassword() {
        return "redirect:/veriport/reset-password";
    }
}
