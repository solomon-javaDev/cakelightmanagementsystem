
package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.catalogue.domain.CakeShape;
import io.sol.cakelightmanagementsystem.catalogue.domain.CakeSpecification;
import io.sol.cakelightmanagementsystem.catalogue.domain.IcingType;
import io.sol.cakelightmanagementsystem.catalogue.domain.ResaleItem;
import io.sol.cakelightmanagementsystem.catalogue.service.CatalogueService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CatalogueService catalogueService;

    @Test
    @WithMockUser(roles = "OWNER")
    @DisplayName("GET /products should return products view with catalogue data")
    void shouldReturnProductsViewWithModelAttributes() throws Exception {

        // Arrange: Prepare sample cake specification
        CakeSpecification cake = CakeSpecification.builder()
                .name("8-Inch Round Vanilla")
                .shape(CakeShape.ROUND)
                .dimension("8-inch")
                .tierCount(1)
                .baseFlavor("Vanilla")
                .basePriceUgx(new BigDecimal("30000"))
                .supportedIcingTypes(Set.of(IcingType.BUTTERCREAM))
                .active(true)
                .build();

        // Arrange: Prepare sample resale item
        ResaleItem candle = ResaleItem.builder()
                .name("Birthday Candle")
                .sku("CNDL-01")
                .sellingPriceUgx(new BigDecimal("2000"))
                .stockQuantity(15)
                .active(true)
                .build();

        // Arrange: Define mock service responses
        given(catalogueService.getActiveCakeSpecifications())
                .willReturn(List.of(cake));

        given(catalogueService.getActiveResaleItems())
                .willReturn(List.of(candle));

        // Act: Send HTTP GET request
        mockMvc.perform(get("/products"))

                // Assert: Verify HTTP response
                .andExpect(status().isOk())

                // Assert: Verify returned view
                .andExpect(view().name("products"))

                // Assert: Verify model attributes
                .andExpect(model().attributeExists("cakeSpecifications"))
                .andExpect(model().attributeExists("resaleItems"))

                // Assert: Verify returned collection sizes
                .andExpect(model().attribute("cakeSpecifications", hasSize(1)))
                .andExpect(model().attribute("resaleItems", hasSize(1)));

        // Verify that the controller requested both collections
        verify(catalogueService).getActiveCakeSpecifications();
        verify(catalogueService).getActiveResaleItems();
    }
}
