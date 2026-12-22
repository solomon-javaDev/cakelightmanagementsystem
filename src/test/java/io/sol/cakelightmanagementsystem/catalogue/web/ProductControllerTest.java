
package io.sol.cakelightmanagementsystem.catalogue.web;

import io.sol.cakelightmanagementsystem.catalogue.domain.CakeShape;
import io.sol.cakelightmanagementsystem.catalogue.domain.CakeSpecification;
import io.sol.cakelightmanagementsystem.catalogue.domain.IcingType;
import io.sol.cakelightmanagementsystem.catalogue.domain.ResaleItem;
import io.sol.cakelightmanagementsystem.catalogue.service.CatalogueService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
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


}
