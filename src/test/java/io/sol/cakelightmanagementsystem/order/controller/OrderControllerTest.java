package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.security.config.VeriportCsrfFields;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@Import(VeriportCsrfFields.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    @DisplayName("GET /orders returns veriport/orders view with populated OrderDashboardViewModel")
    void shouldReturnVeriportOrdersDashboard() throws Exception {
        Order sampleOrder = Order.builder()
                .id(101L)
                .customerName("Alice Smith")
                .contactPhone("555-0199")
                .orderDate(LocalDate.of(2026, 12, 29))
                .deliveryDate(LocalDate.of(2026, 12, 31))
                .status(OrderStatus.PENDING)
                .build();

        when(orderService.getAllOrders()).thenReturn(List.of(sampleOrder));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/orders"))
                .andExpect(model().attributeExists("model"))
                .andExpect(model().attributeExists("csrf"));
    }
}
