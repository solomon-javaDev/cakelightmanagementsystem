package io.sol.cakelightmanagementsystem.order.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    @DisplayName("Should create order with customer details, order date, delivery date, and default status")
    void shouldCreateValidOrder() {
        LocalDate orderDate = LocalDate.now();
        LocalDate deliveryDate = orderDate.plusDays(3);

        Order order = Order.builder()
                .customerName("Alice Namubiru")
                .contactPhone("+256701234567")
                .orderDate(orderDate)
                .deliveryDate(deliveryDate)
                .status(OrderStatus.PENDING)
                .build();

        order.prePersist();

        assertEquals("Alice Namubiru", order.getCustomerName());
        assertEquals("+256701234567", order.getContactPhone());
        assertEquals(orderDate, order.getOrderDate());
        assertEquals(deliveryDate, order.getDeliveryDate());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertNotNull(order.getCreatedAt());
        assertNotNull(order.getUpdatedAt());
    }

    @Test
    @DisplayName("Should support status transitions across order lifecycle")
    void shouldSupportStatusTransitions() {
        Order order = Order.builder()
                .customerName("Bob Mukasa")
                .contactPhone("+256772123456")
                .orderDate(LocalDate.now())
                .status(OrderStatus.PENDING)
                .build();

        order.setStatus(OrderStatus.CONFIRMED);
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());

        order.setStatus(OrderStatus.IN_PRODUCTION);
        assertEquals(OrderStatus.IN_PRODUCTION, order.getStatus());

        order.setStatus(OrderStatus.READY);
        assertEquals(OrderStatus.READY, order.getStatus());

        order.setStatus(OrderStatus.DELIVERED);
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }
}
