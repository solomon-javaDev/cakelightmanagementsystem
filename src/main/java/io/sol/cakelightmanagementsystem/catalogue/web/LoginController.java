package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.OxbowModel;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;
import java.util.stream.Collectors;

@Controller
public class LoginController {

    private static final Set<String> STAFF_ROLES = Set.of(
            "ROLE_OWNER",
            "ROLE_BAKER",
            "ROLE_INVENTORY",
            "ROLE_SALES",
            "ROLE_MANAGER"
    );

    @GetMapping("/")
    public String rootRedirect(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            Set<String> roles = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toSet());

            if (roles.stream().anyMatch(STAFF_ROLES::contains)) {
                return "redirect:/veriport/overview";
            } else if (roles.contains("ROLE_CUSTOMER")) {
                return "redirect:/oxbow/orders";
            }
        }
        return "redirect:/products/list";
    }

    @GetMapping({"/login", "/oxbow/sign-in", "/oxbow/sign-in.html"})
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String logout,
                        Authentication authentication,
                        Model model) {
        if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getPrincipal())) {
            Set<String> roles = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toSet());

            if (roles.stream().anyMatch(STAFF_ROLES::contains)) {
                return "redirect:/veriport/overview";
            } else if (roles.contains("ROLE_CUSTOMER")) {
                return "redirect:/oxbow/orders";
            }
        }

        OxbowModel sample = OxbowModel.sample();
        String problemMessage = error != null ? "Invalid email or password. Please try again." : "";
        String noticeMessage = logout != null ? "You have been logged out successfully." : "";

        OxbowModel.SignInForm form = new OxbowModel.SignInForm(
                noticeMessage,
                problemMessage,
                new OxbowModel.Field("", ""),
                ""
        );

        OxbowModel oxbowModel = OxbowModel.from(sample)
                .brand("Cakelight Bakery")
                .legalName("Cakelight Bakery Kyengera")
                .address("Kyengera Masanda zone, opposite Mugwanya Summit College")
                .signIn(form)
                .build();

        model.addAttribute("model", oxbowModel);
        return "oxbow/sign-in";
    }

    @GetMapping({"/veriport/login", "/veriport/login.html"})
    public String veriportLoginRedirect() {
        return "redirect:/login";
    }
}
