package io.sol.cakelightmanagementsystem.order.service;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;

    /**
     * Method to get all orders from the repository
     * @return
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByOrderDateDescCreatedAtDesc();
    }

    /**
     * Method that checks the orders in the repository and returns the Optional Order related to the provided Id
     *
     * @param id
     * @return
     */
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    /**
     * Method that makes it easy to retrieve orders connected to a customer name
     * @param customerName
     * @return
     */
    public List<Order> getOrdersByCustomerName(String customerName) {
        return orderRepository.findByCustomerNameIgnoreCase(customerName);
    }

    /**
     * Method that enables viewing a list of orders linked to a phone contact
     * @param contactPhone
     * @return
     */
    public List<Order> getOrdersByContactPhone(String contactPhone) {
        return orderRepository.findByContactPhone(contactPhone);
    }

    /**
     * Method that is used to create a new order in the database
     *
     * @param customerName
     * @param contactPhone
     * @param orderDate
     * @param deliveryDate
     * @return
     */
    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate) {
        Order order = Order.builder()
                .customerName(customerName)
                .contactPhone(contactPhone)
                .orderDate(orderDate != null ? orderDate : LocalDate.now())
                .deliveryDate(deliveryDate)
                .status(OrderStatus.PENDING)
                .build();
        return orderRepository.save(order);
    }

    /**
     * The method enables update of the order status for progress tracking
     * @param orderId
     * @param newStatus
     * @return
     */
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id: " + orderId));
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    /**
     * This method enables the user to retrieve orders by status, which will also be handy
     * in 
     * @param status
     * @return
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }
}
