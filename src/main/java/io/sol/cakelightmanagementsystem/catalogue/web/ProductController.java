package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.catalogue.service.CatalogueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final CatalogueService catalogueService;

    @GetMapping
    public String listProductsAtRoot(Model model) {
        return listProducts(model);
    }

    @GetMapping("/list")
    public String listProducts(Model model) {
        model.addAttribute("cakeSpecifications", catalogueService.getActiveCakeSpecifications());
        model.addAttribute("resaleItems", catalogueService.getActiveResaleItems());
        return "products";
    }
}
