package io.sol.cakelightmanagementsystem.order.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Customer name is required")
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotBlank(message = "Contact phone number is required")
    @Column(name = "contact_phone", nullable = false)
    private String contactPhone;

    @NotNull(message = "Order date is required")
    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @NotNull(message = "Delivery date required")
    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    @NotNull(message = "Order status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private OrderStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "notes")
    private String cakeDetails;

    @Column(name = "price", precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "deposit", precision = 12, scale = 2)
    private BigDecimal deposit;

    @Column(name = "balance", precision = 12, scale = 2)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_status", length = 50)
    private OrderStatus previousStatus;

    @Column(name = "balance_cleared", nullable = false)
    private boolean balanceCleared;

    @Column(name = "balance_cleared_at")
    private LocalDateTime balanceClearedAt;

    public BigDecimal getBalance() {
        BigDecimal total = price != null ? price : BigDecimal.ZERO;
        BigDecimal paid = deposit != null ? deposit : BigDecimal.ZERO;
        return total.subtract(paid).max(BigDecimal.ZERO);
    }

    public boolean isBalanceSettled() {
        return balanceCleared || (price != null && getBalance().signum() == 0);
    }


    public LocalDate getDueDate() {
        return deliveryDate != null ? deliveryDate : orderDate;
    }

    @PrePersist
    public void prePersist() {
        refreshBalance();
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
        if (orderDate == null) {
            orderDate = LocalDate.now();
        }
        if (status == null) {
            status = OrderStatus.PENDING;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
        refreshBalance();
    }

    private void refreshBalance() {
        this.balance = getBalance();
    }
}