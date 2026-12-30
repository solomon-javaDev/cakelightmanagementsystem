package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class OrderControllerTest {

    @Test
    void shouldReturnOrdersDashboardWithViewModel() {
        OrderService orderService = mock(OrderService.class);

        Order order = Order.builder()
                .id(42L)
                .customerName("Amina K.")
                .contactPhone("+256700000000")
                .orderDate(LocalDate.of(2026, 12, 30))
                .deliveryDate(LocalDate.of(2027, 1, 3))
                .status(OrderStatus.CONFIRMED)
                .build();

        when(orderService.getAllOrders()).thenReturn(List.of(order));

        ExtendedModelMap model = new ExtendedModelMap();
        String viewName = new OrderController(orderService).getOrders(null, model);

        Assertions.assertEquals("veriport/orders", viewName);
        Assertions.assertTrue(model.containsAttribute("model"));

        OrderDashboardViewModel dashboard =
                (OrderDashboardViewModel) model.getAttribute("model");
        Assertions.assertNotNull(dashboard);
        Assertions.assertEquals("1 order", dashboard.recordCount());
        Assertions.assertEquals(1, dashboard.orders().size());
        Assertions.assertEquals("Amina K.", dashboard.orders().getFirst().customerName());
    }
}
