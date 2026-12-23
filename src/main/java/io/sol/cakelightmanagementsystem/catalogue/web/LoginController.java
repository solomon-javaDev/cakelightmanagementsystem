package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.VeriportModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    String login(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("model", VeriportModel.sample()
        );
        return error == null ? "veriport/login" : "veriport/login-error";
    }
}
