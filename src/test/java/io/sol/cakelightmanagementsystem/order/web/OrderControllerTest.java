package io.sol.cakelightmanagementsystem.order.web;

import io.sol.cakelightmanagementsystem.OxbowCsrfFields;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.security.config.CustomAuthenticationSuccessHandler;
import io.sol.cakelightmanagementsystem.security.config.SecurityConfig;
import io.sol.cakelightmanagementsystem.security.service.CustomUserDetailsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@Import({SecurityConfig.class, CustomAuthenticationSuccessHandler.class, OxbowCsrfFields.class})
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private CustomUserDetailsService userDetailsService;

    @Test
    @DisplayName("Anonymous users trying to access /oxbow/orders should be redirected to login")
    void anonymousUserRedirectedToLogin() throws Exception {
        mockMvc.perform(get("/oxbow/orders"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @DisplayName("Authenticated customer can access /oxbow/orders and view orders")
    @WithMockUser(username = "customer@cakelight.com", roles = "CUSTOMER")
    void customerCanViewOrders() throws Exception {
        Order sampleOrder = Order.builder()
                .id(101L)
                .customerName("Jane Doe")
                .contactPhone("+256700112233")
                .orderDate(LocalDate.now())
                .deliveryDate(LocalDate.now().plusDays(2))
                .status(OrderStatus.CONFIRMED)
                .build();

        when(orderService.getAllOrders()).thenReturn(List.of(sampleOrder));

        mockMvc.perform(get("/oxbow/orders"))
                .andExpect(status().isOk())
                .andExpect(view().name("oxbow/orders"))
                .andExpect(model().attributeExists("model"));
    }
}
