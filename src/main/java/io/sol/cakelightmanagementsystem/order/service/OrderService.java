package io.sol.cakelightmanagementsystem.order.service;

import io.sol.cakelightmanagementsystem.notification.domain.NotificationEvent;
import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMM dd, yyyy");

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderService(OrderRepository orderRepository) {
        this(orderRepository, null);
    }

    @Autowired
    public OrderService(OrderRepository orderRepository, @Autowired(required = false) NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllByDeletedAtIsNullOrderByOrderDateDescCreatedAtDesc();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findByIdAndDeletedAtIsNull(id);
    }

    public List<Order> getOrdersByCustomerName(String customerName) {
        return orderRepository.findByCustomerNameIgnoreCaseAndDeletedAtIsNull(customerName);
    }

    public List<Order> getOrdersByContactPhone(String contactPhone) {
        return orderRepository.findByContactPhoneAndDeletedAtIsNull(contactPhone);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, null, null, null);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate, String cakeDetails) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, null, null);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, String actorEmail) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, null, actorEmail);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate,
                             String cakeDetails, BigDecimal price, String actorEmail) {
        Order order = Order.builder()
                .customerName(customerName)
                .contactPhone(contactPhone)
                .orderDate(orderDate != null ? orderDate : LocalDate.now())
                .deliveryDate(deliveryDate)
                .cakeDetails(cakeDetails)
                .price(price)
                .status(OrderStatus.PENDING)
                .build();
        Order saved = orderRepository.save(order);

        if (notificationService != null) {
            notificationService.notifyOrderAction(
                    saved.getId(),
                    NotificationEvent.ORDER_CREATED,
                    "Order #" + saved.getId() + " created for " + saved.getCustomerName() + ".",
                    resolveActor(actorEmail)
            );
        }
        return saved;
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        return updateOrderStatus(orderId, newStatus, null);
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus, String actorEmail) {
        Order order = getActiveOrder(orderId);
        if (newStatus == null || !order.getStatus().canTransitionTo(newStatus)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Invalid order status transition from " + order.getStatus() + " to " + newStatus);
        }
        order.setStatus(newStatus);
        Order saved = orderRepository.save(order);

        if (notificationService != null) {
            NotificationEvent event;
            String message;
            if (newStatus == OrderStatus.READY) {
                event = NotificationEvent.MARKED_READY;
                message = "Order #" + saved.getId() + " marked Ready.";
            } else if (newStatus == OrderStatus.CANCELLED) {
                event = NotificationEvent.ORDER_CANCELLED;
                message = "Order #" + saved.getId() + " was cancelled.";
            } else {
                event = NotificationEvent.STATUS_CHANGED;
                message = "Order #" + saved.getId() + " status changed to " + formatStatusName(newStatus) + ".";
            }
            notificationService.notifyOrderAction(saved.getId(), event, message, resolveActor(actorEmail));
        }

        return saved;
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                null, null, null, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, null, null, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, String actorEmail) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, null, actorEmail, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, BigDecimal price,
                             String actorEmail) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, price, actorEmail, true);
    }

    private Order updateOrder(Long orderId, String customerName, String contactPhone,
                              LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, BigDecimal price,
                              String actorEmail, boolean updatePrice) {
        Order order = getActiveOrder(orderId);
        boolean dueDateChanged = !Objects.equals(order.getDeliveryDate(), deliveryDate);
        order.setCustomerName(customerName);
        order.setContactPhone(contactPhone);
        order.setOrderDate(orderDate);
        order.setDeliveryDate(deliveryDate);
        order.setCakeDetails(cakeDetails);
        if (updatePrice) {
            order.setPrice(price);
        }
        Order saved = orderRepository.save(order);

        if (notificationService != null) {
            NotificationEvent event;
            String message;
            if (dueDateChanged) {
                event = NotificationEvent.DUE_DATE_CHANGED;
                String dueStr = saved.getDeliveryDate() != null ? saved.getDeliveryDate().format(DATE_FORMATTER) : "Not scheduled";
                message = "Order #" + saved.getId() + " due date changed to " + dueStr + ".";
            } else {
                event = NotificationEvent.STATUS_CHANGED;
                message = "Order #" + saved.getId() + " details updated.";
            }
            notificationService.notifyOrderAction(saved.getId(), event, message, resolveActor(actorEmail));
        }

        return saved;
    }

    @Transactional
    public void softDeleteOrder(Long orderId) {
        softDeleteOrder(orderId, null);
    }

    @Transactional
    public void softDeleteOrder(Long orderId, String actorEmail) {
        Order order = getActiveOrder(orderId);
        order.setDeletedAt(LocalDateTime.now());
        orderRepository.save(order);

        if (notificationService != null) {
            notificationService.notifyOrderAction(
                    orderId,
                    NotificationEvent.ORDER_CANCELLED,
                    "Order #" + orderId + " deleted.",
                    resolveActor(actorEmail)
            );
        }
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatusAndDeletedAtIsNull(status);
    }

    private Order getActiveOrder(Long orderId) {
        return orderRepository.findByIdAndDeletedAtIsNull(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found with id: " + orderId));
    }

    private String resolveActor(String explicitActor) {
        if (explicitActor != null && !explicitActor.isBlank()) {
            return explicitActor;
        }
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            return auth.getName();
        }
        return null;
    }

    private String formatStatusName(OrderStatus status) {
        return switch (status) {
            case PENDING -> "Pending";
            case CONFIRMED -> "Confirmed";
            case IN_PRODUCTION -> "In Production";
            case READY -> "Ready";
            case DELIVERED -> "Delivered";
            case CANCELLED -> "Cancelled";
        };
    }
}
