package io.sol.cakelightmanagementsystem.order.domain;

import java.util.Set;

public enum OrderStatus {
    PENDING,
    CONFIRMED,
    IN_PRODUCTION,
    READY,
    DELIVERED,
    CANCELLED;

    public Set<OrderStatus> allowedTransitions() {
        return switch (this) {
            case PENDING -> Set.of(CONFIRMED, CANCELLED);
            case CONFIRMED -> Set.of(IN_PRODUCTION, CANCELLED);
            case IN_PRODUCTION -> Set.of(READY, CANCELLED);
            case READY -> Set.of(DELIVERED);
            case DELIVERED, CANCELLED -> Set.of();
        };
    }

    public boolean canTransitionTo(OrderStatus nextStatus) {
        return allowedTransitions().contains(nextStatus);
    }
}
