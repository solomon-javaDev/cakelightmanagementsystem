package io.sol.cakelightmanagementsystem.order.service;

import io.sol.cakelightmanagementsystem.notification.domain.NotificationEvent;
import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final NotificationService notificationService = mock(NotificationService.class);
    private final OrderService orderService = new OrderService(orderRepository, notificationService);

    @Test
    void shouldCreateOrderWithCakeDetailsAndNotify() {
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order o = invocation.getArgument(0);
            o.setId(10L);
            return o;
        });

        Order created = orderService.createOrder(
                "Amina K.",
                "+256700000000",
                LocalDate.of(2026, 12, 31),
                LocalDate.of(2027, 1, 2),
                "3-tier red velvet with cream cheese",
                new BigDecimal("78500.50"),
                "staff@cakelight.com"
        );

        assertNotNull(created);
        assertEquals(10L, created.getId());
        assertEquals("3-tier red velvet with cream cheese", created.getCakeDetails());
        assertEquals(new BigDecimal("78500.50"), created.getPrice());
        assertEquals(OrderStatus.PENDING, created.getStatus());

        verify(notificationService).notifyOrderAction(
                eq(10L),
                eq(NotificationEvent.ORDER_CREATED),
                contains("Amina K."),
                eq("staff@cakelight.com")
        );
    }

    @Test
    void shouldSoftDeleteOrderWithoutChangingItsStatus() {
        Order order = orderWithStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        orderService.softDeleteOrder(1L);

        assertNotNull(order.getDeletedAt());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        verify(orderRepository).save(order);
    }

    @Test
    void shouldRejectInvalidOrderStatusTransition() {
        Order order = orderWithStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));

        assertThrows(ResponseStatusException.class,
                () -> orderService.updateOrderStatus(1L, OrderStatus.READY));
    }

    @Test
    void shouldAllowAValidOrderStatusTransitionAndNotify() {
        Order order = orderWithStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order updated = orderService.updateOrderStatus(1L, OrderStatus.CONFIRMED, "baker@cakelight.com");

        assertEquals(OrderStatus.CONFIRMED, updated.getStatus());
        verify(notificationService).notifyOrderAction(
                eq(1L),
                eq(NotificationEvent.STATUS_CHANGED),
                contains("Confirmed"),
                eq("baker@cakelight.com")
        );
    }

    @Test
    void shouldUndoOnlyTheMostRecentStatusTransition() {
        Order order = orderWithStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));
        orderService.updateOrderStatus(1L, OrderStatus.CONFIRMED);
        orderService.updateOrderStatus(1L, OrderStatus.IN_PRODUCTION);

        Order undone = orderService.undoLastStatusChange(1L);

        assertEquals(OrderStatus.CONFIRMED, undone.getStatus());
        assertNull(undone.getPreviousStatus());
    }

    @Test
    void shouldMarkBalanceClearedAfterDeliveryWithoutChangingCalculatedBalance() {
        Order order = orderWithStatus(OrderStatus.DELIVERED);
        order.setPrice(new BigDecimal("80000"));
        order.setDeposit(new BigDecimal("50000"));
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order cleared = orderService.markBalanceCleared(1L);

        assertTrue(cleared.isBalanceCleared());
        assertNotNull(cleared.getBalanceClearedAt());
        assertEquals(new BigDecimal("30000"), cleared.getBalance());
    }

    @Test
    void shouldNotifyMarkedReadyWhenTransitioningToReady() {
        Order order = orderWithStatus(OrderStatus.IN_PRODUCTION);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order updated = orderService.updateOrderStatus(1L, OrderStatus.READY, "baker@cakelight.com");

        assertEquals(OrderStatus.READY, updated.getStatus());
        verify(notificationService).notifyOrderAction(
                eq(1L),
                eq(NotificationEvent.MARKED_READY),
                contains("marked Ready"),
                eq("baker@cakelight.com")
        );
    }

    @Test
    void shouldNotifyDueDateChangedWhenDeliveryDateChanges() {
        Order order = orderWithStatus(OrderStatus.CONFIRMED);
        order.setDeliveryDate(LocalDate.of(2027, 1, 1));
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order updated = orderService.updateOrder(
                1L,
                "Example Customer",
                "0700000000",
                LocalDate.of(2026, 12, 30),
                LocalDate.of(2027, 1, 5),
                "Updated cake notes",
                new BigDecimal("92000"),
                "manager@cakelight.com"
        );

        assertEquals("Updated cake notes", updated.getCakeDetails());
        assertEquals(new BigDecimal("92000"), updated.getPrice());
        assertEquals(LocalDate.of(2027, 1, 5), updated.getDeliveryDate());
        verify(notificationService).notifyOrderAction(
                eq(1L),
                eq(NotificationEvent.DUE_DATE_CHANGED),
                contains("due date changed"),
                eq("manager@cakelight.com")
        );
    }

    @Test
    void shouldPreservePriceWhenUsingTheLegacyOrderUpdateMethod() {
        Order order = orderWithStatus(OrderStatus.CONFIRMED);
        order.setPrice(new BigDecimal("45000"));
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order updated = orderService.updateOrder(
                1L,
                "Example Customer",
                "0700000000",
                LocalDate.of(2026, 12, 31),
                null,
                "Updated cake notes");

        assertEquals(new BigDecimal("45000"), updated.getPrice());
    }

    private Order orderWithStatus(OrderStatus status) {
        return Order.builder()
                .id(1L)
                .customerName("Example Customer")
                .contactPhone("0700000000")
                .orderDate(LocalDate.of(2026, 12, 30))
                .status(status)
                .build();
    }
}
