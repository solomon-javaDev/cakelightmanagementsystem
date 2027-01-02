package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import io.sol.cakelightmanagementsystem.order.web.OrderRowView;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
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
                .cakeDetails("Strawberry shortcake")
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
        Assertions.assertEquals("Strawberry shortcake", dashboard.orders().getFirst().cakeDetails());
    }

    @Test
    void shouldSegregateDueOrdersAndReadyOrdersInThreeBlocks() {
        OrderService orderService = mock(OrderService.class);
        LocalDate today = LocalDate.now();

        // 1. Overdue order (due yesterday, not ready)
        Order overdueOrder = Order.builder()
                .id(1L)
                .customerName("Overdue Customer")
                .contactPhone("0700000001")
                .cakeDetails("Chocolate ganache")
                .orderDate(today.minusDays(5))
                .deliveryDate(today.minusDays(1))
                .status(OrderStatus.IN_PRODUCTION)
                .build();

        // 2. Due today order
        Order dueTodayOrder = Order.builder()
                .id(2L)
                .customerName("Today Customer")
                .contactPhone("0700000002")
                .cakeDetails("Vanilla sponge with fruit")
                .orderDate(today.minusDays(2))
                .deliveryDate(today)
                .status(OrderStatus.PENDING)
                .build();

        // 3. Due next week order (outside today range)
        Order dueFutureOrder = Order.builder()
                .id(3L)
                .customerName("Future Customer")
                .contactPhone("0700000003")
                .cakeDetails("Wedding fruit cake")
                .orderDate(today)
                .deliveryDate(today.plusDays(7))
                .status(OrderStatus.CONFIRMED)
                .build();

        // 4. Ready order (should only be in ready block, ignored date range)
        Order readyOrder = Order.builder()
                .id(4L)
                .customerName("Ready Customer")
                .contactPhone("0700000004")
                .cakeDetails("Lemon drizzle cake")
                .orderDate(today.minusDays(3))
                .deliveryDate(today.plusDays(1))
                .status(OrderStatus.READY)
                .createdAt(LocalDateTime.now().minusHours(2))
                .updatedAt(LocalDateTime.now().minusMinutes(30))
                .build();

        when(orderService.getAllOrders()).thenReturn(List.of(overdueOrder, dueTodayOrder, dueFutureOrder, readyOrder));

        OrderController controller = new OrderController(orderService);
        ExtendedModelMap model = new ExtendedModelMap();

        // Query default range: "today"
        String view = controller.getOrders("today", null, null, null, null, model);
        assertEquals("veriport/orders", view);

        OrderDashboardViewModel dashboard = (OrderDashboardViewModel) model.getAttribute("model");
        assertNotNull(dashboard);

        // Status cards
        assertNotNull(dashboard.stats());
        assertEquals(6, dashboard.stats().size());

        // Due Block:
        // Overdue order is on top (id 1), followed by due today order (id 2). Ready order (id 4) is excluded. Future order (id 3) is excluded.
        List<OrderRowView> dueOrders = dashboard.dueOrders();
        assertEquals(2, dueOrders.size());
        assertEquals(1L, dueOrders.get(0).id());
        assertTrue(dueOrders.get(0).isOverdue());
        assertEquals("Chocolate ganache", dueOrders.get(0).cakeDetails());

        assertEquals(2L, dueOrders.get(1).id());
        assertFalse(dueOrders.get(1).isOverdue());
        assertEquals("Vanilla sponge with fruit", dueOrders.get(1).cakeDetails());

        // Ready Block:
        // Contains Ready order (id 4) regardless of date range
        List<OrderRowView> readyOrders = dashboard.readyOrders();
        assertEquals(1, readyOrders.size());
        assertEquals(4L, readyOrders.getFirst().id());
        assertEquals("Lemon drizzle cake", readyOrders.getFirst().cakeDetails());
    }

    @Test
    void shouldFilterByStatusCardClick() {
        OrderService orderService = mock(OrderService.class);
        LocalDate today = LocalDate.now();

        Order pendingOrder = Order.builder()
                .id(1L)
                .customerName("Pending Customer")
                .contactPhone("0700000001")
                .orderDate(today)
                .deliveryDate(today)
                .status(OrderStatus.PENDING)
                .build();

        Order confirmedOrder = Order.builder()
                .id(2L)
                .customerName("Confirmed Customer")
                .contactPhone("0700000002")
                .orderDate(today)
                .deliveryDate(today)
                .status(OrderStatus.CONFIRMED)
                .build();

        when(orderService.getAllOrders()).thenReturn(List.of(pendingOrder, confirmedOrder));

        OrderController controller = new OrderController(orderService);
        ExtendedModelMap model = new ExtendedModelMap();

        // Filter by CONFIRMED
        controller.getOrders("today", null, null, "CONFIRMED", null, model);
        OrderDashboardViewModel dashboard = (OrderDashboardViewModel) model.getAttribute("model");
        assertNotNull(dashboard);

        assertEquals("CONFIRMED", dashboard.activeStatus());
        assertEquals(1, dashboard.dueOrders().size());
        assertEquals(2L, dashboard.dueOrders().getFirst().id());

        // Check active stat card
        var confirmedStat = dashboard.stats().stream()
                .filter(s -> s.status() == OrderStatus.CONFIRMED)
                .findFirst().orElseThrow();
        assertTrue(confirmedStat.isActive());
        // Clicking active card clears the status filter
        assertEquals("/orders?range=today", confirmedStat.filterUrl());

        var pendingStat = dashboard.stats().stream()
                .filter(s -> s.status() == OrderStatus.PENDING)
                .findFirst().orElseThrow();
        assertFalse(pendingStat.isActive());
        assertEquals("/orders?range=today&status=PENDING", pendingStat.filterUrl());
    }

    @Test
    void shouldRestoreTheMostRecentlySelectedOrderFiltersFromSession() {
        OrderService orderService = mock(OrderService.class);
        when(orderService.getAllOrders()).thenReturn(List.of());
        OrderController controller = new OrderController(orderService);
        MockHttpSession session = new MockHttpSession();

        controller.getOrders("this_month", null, null, "PENDING", null, new ExtendedModelMap(), session);
        ExtendedModelMap restoredModel = new ExtendedModelMap();
        controller.getOrders(null, null, null, null, null, restoredModel, session);

        OrderDashboardViewModel dashboard = (OrderDashboardViewModel) restoredModel.getAttribute("model");
        assertNotNull(dashboard);
        assertEquals("this_month", dashboard.activeRange());
        assertEquals("PENDING", dashboard.activeStatus());
    }

    @Test
    void shouldShowOrderDetailsForAnActiveOrder() {
        Order order = Order.builder()
                .id(17L)
                .customerName("Example customer")
                .contactPhone("0700000000")
                .orderDate(LocalDate.of(2026, 12, 30))
                .deliveryDate(LocalDate.of(2027, 1, 2))
                .price(new java.math.BigDecimal("24500"))
                .status(OrderStatus.CONFIRMED)
                .build();
        OrderService orderService = mock(OrderService.class);
        when(orderService.getOrderById(17L)).thenReturn(java.util.Optional.of(order));
        when(orderService.getAllOrders()).thenReturn(List.of(order));
        ExtendedModelMap model = new ExtendedModelMap();

        String view = new OrderController(orderService).orderDetails(17L, model);

        assertEquals("veriport/order-details", view);
        OrderRowView details = (OrderRowView) model.getAttribute("order");
        assertEquals("UGX 24,500", details.priceFormatted());
    }
}
