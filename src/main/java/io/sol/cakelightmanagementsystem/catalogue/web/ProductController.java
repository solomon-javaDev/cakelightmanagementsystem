package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.OxbowModel;
import io.sol.cakelightmanagementsystem.catalogue.service.CatalogueService;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final CatalogueService catalogueService;

    @GetMapping("/products/list")
    public String listProducts(Model model) {

        var items = new ArrayList<OxbowModel.Product>();

        catalogueService.getActiveCakeSpecifications().forEach(item -> items.add(card(item.getName(), 
                item.getDimension() + " " +item.getBaseFlavor(), true, item.getBasePriceUgx(), false
                )));
        catalogueService.getActiveResaleItems().forEach(item -> {
            items.add(card(item.getName(),"",false,item.getSellingPriceUgx(),
                    item.getStockQuantity() == 0
                    ));
        });

      model.addAttribute("model", OxbowModel.from(OxbowModel.sample())
              .brand("Cakelight Bakery")
              .legalName("Cakelight Bakery Kyengera")
              .address("Kyengera Masanda zone, opposite Mugwanya Summit College")
              .cartCount("0")
              .categoryName("Cakes and Party Items")
              .categoryIntro("freshly baked in Kyengera")
              .origins(List.of()).roasts(List.of()).sorts(List.of())
              .coffee(items)  //The field name will stay coffee, for conveniece with Dan Vega's template
              .pageRange("").pages(List.of()).nextPage("")
              .build()
      );

        return "oxbow/category";
    }

    private OxbowModel.Product card(@NotBlank String name, String notes, boolean from, @NotNull @DecimalMin(value = "0.01",
            message = "Base price must be greater than zero")
    BigDecimal basePriceUgx, boolean soldOut) {
            return new
                    OxbowModel.Product(name, "#", "","",notes, from, "UGX "+
                    new DecimalFormat("#,##0").format(basePriceUgx),"",false,soldOut);
    }
}
