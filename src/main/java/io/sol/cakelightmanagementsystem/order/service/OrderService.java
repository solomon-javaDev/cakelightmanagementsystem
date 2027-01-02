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
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, null, null, null, null);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate, String cakeDetails) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, null, null, null);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, String actorEmail) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, null, null, actorEmail);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate,
                             String cakeDetails, BigDecimal price, String actorEmail) {
        return createOrder(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, price, null, actorEmail);
    }

    @Transactional
    public Order createOrder(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate,
                             String cakeDetails, BigDecimal price, BigDecimal deposit, String actorEmail) {
        validateFinancialTerms(price, deposit);
        Order order = Order.builder()
                .customerName(customerName)
                .contactPhone(contactPhone)
                .orderDate(orderDate != null ? orderDate : LocalDate.now())
                .deliveryDate(deliveryDate)
                .cakeDetails(cakeDetails)
                .price(price)
                .deposit(deposit != null ? deposit : BigDecimal.ZERO)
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
        order.setPreviousStatus(order.getStatus());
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
    public Order undoLastStatusChange(Long orderId) {
        Order order = getActiveOrder(orderId);
        if (order.getPreviousStatus() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "There is no status change to undo");
        }
        order.setStatus(order.getPreviousStatus());
        order.setPreviousStatus(null);
        Order saved = orderRepository.save(order);
        if (notificationService != null) {
            notificationService.notifyOrderAction(
                    saved.getId(),
                    NotificationEvent.STATUS_CHANGED,
                    "Order #" + saved.getId() + " status change undone; status is now "
                            + formatStatusName(saved.getStatus()) + ".",
                    resolveActor(null));
        }
        return saved;
    }

    @Transactional
    public Order markBalanceCleared(Long orderId) {
        Order order = getActiveOrder(orderId);
        if (order.getStatus() != OrderStatus.DELIVERED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "The balance can only be cleared after delivery");
        }
        if (order.getBalance().signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "There is no outstanding balance to clear");
        }
        if (order.isBalanceCleared()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The balance is already cleared");
        }
        order.setBalanceCleared(true);
        order.setBalanceClearedAt(LocalDateTime.now());
        Order saved = orderRepository.save(order);
        if (notificationService != null) {
            notificationService.notifyOrderAction(
                    saved.getId(),
                    NotificationEvent.STATUS_CHANGED,
                    "Order #" + saved.getId() + " balance marked as cleared.",
                    resolveActor(null));
        }
        return saved;
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                null, null, BigDecimal.ZERO, null, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, null, BigDecimal.ZERO, null, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, String actorEmail) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, null, BigDecimal.ZERO, actorEmail, false);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, BigDecimal price,
                             String actorEmail) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, price, null, actorEmail, true);
    }

    @Transactional
    public Order updateOrder(Long orderId, String customerName, String contactPhone,
                             LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, BigDecimal price,
                             BigDecimal deposit, String actorEmail) {
        return updateOrder(orderId, customerName, contactPhone, orderDate, deliveryDate,
                cakeDetails, price, deposit, actorEmail, true);
    }

    private Order updateOrder(Long orderId, String customerName, String contactPhone,
                              LocalDate orderDate, LocalDate deliveryDate, String cakeDetails, BigDecimal price,
                              BigDecimal deposit, String actorEmail, boolean updatePrice) {
        if (updatePrice) {
            validateFinancialTerms(price, deposit);
        }
        Order order = getActiveOrder(orderId);
        boolean dueDateChanged = !Objects.equals(order.getDeliveryDate(), deliveryDate);
        order.setCustomerName(customerName);
        order.setContactPhone(contactPhone);
        order.setOrderDate(orderDate);
        order.setDeliveryDate(deliveryDate);
        order.setCakeDetails(cakeDetails);
        if (updatePrice) {
            BigDecimal nextDeposit = deposit != null ? deposit : BigDecimal.ZERO;
            boolean financialTermsChanged = !sameAmount(order.getPrice(), price)
                    || !sameAmount(order.getDeposit(), nextDeposit);
            order.setPrice(price);
            order.setDeposit(nextDeposit);
            if (financialTermsChanged) {
                order.setBalanceCleared(false);
                order.setBalanceClearedAt(null);
            }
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

    private boolean sameAmount(BigDecimal first, BigDecimal second) {
        return first == null ? second == null : second != null && first.compareTo(second) == 0;
    }

    private void validateFinancialTerms(BigDecimal price, BigDecimal deposit) {
        BigDecimal normalizedDeposit = deposit != null ? deposit : BigDecimal.ZERO;
        if (price == null || price.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order price is required and must be positive");
        }
        if (normalizedDeposit.signum() < 0 || normalizedDeposit.compareTo(price) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Deposit must be between zero and the order price");
        }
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
