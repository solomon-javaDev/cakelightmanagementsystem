package io.sol.cakelightmanagementsystem.order.repository;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findAllByOrderByOrderDateDescCreatedAtDesc();
    List<Order> findByCustomerNameIgnoreCase(String customerName);
    List<Order> findByContactPhone(String contactPhone);
    List<Order> findByStatus(OrderStatus status);
}
