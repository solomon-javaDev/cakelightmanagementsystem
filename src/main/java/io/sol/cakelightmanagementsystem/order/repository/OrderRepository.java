package io.sol.cakelightmanagementsystem.order.repository;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findAllByDeletedAtIsNullOrderByOrderDateDescCreatedAtDesc();
    Optional<Order> findByIdAndDeletedAtIsNull(Long id);
    List<Order> findByCustomerNameIgnoreCaseAndDeletedAtIsNull(String customerName);
    List<Order> findByContactPhoneAndDeletedAtIsNull(String contactPhone);
    List<Order> findByStatusAndDeletedAtIsNull(OrderStatus status);
}
