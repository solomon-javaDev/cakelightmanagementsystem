package io.sol.cakelightmanagementsystem.customer;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CustomerLogin {

    @GetMapping("oxbow/register")
    public String loadRegister(Model model){
        return "oxbow/register";
    }

    @PostMapping("oxbow/register")
    public String register(Model model){

        return "oxbow/register";
    }

}
