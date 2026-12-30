package io.sol.cakelightmanagementsystem.order.service;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.web.server.ResponseStatusException;

class OrderServiceTest {

    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final OrderService orderService = new OrderService(orderRepository);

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
    void shouldAllowAValidOrderStatusTransition() {
        Order order = orderWithStatus(OrderStatus.PENDING);
        when(orderRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order updated = orderService.updateOrderStatus(1L, OrderStatus.CONFIRMED);

        assertEquals(OrderStatus.CONFIRMED, updated.getStatus());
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
