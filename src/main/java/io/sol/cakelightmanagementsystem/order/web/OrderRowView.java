package io.sol.cakelightmanagementsystem.order.web;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;

import java.time.format.DateTimeFormatter;
import java.util.List;

public record OrderRowView(
        Long id,
        String customerName,
        String contactPhone,
        String orderDateFormatted,
        String deliveryDateFormatted,
        String statusDisplayName,
        String statusBadgeClass,
        List<StatusOption> nextStatuses
) {
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MMM dd, yyyy");

    public static OrderRowView fromDomain(Order order) {
        String orderDate = order.getOrderDate() == null
                ? "-"
                : order.getOrderDate().format(DATE_FORMATTER);
        String deliveryDate = order.getDeliveryDate() == null
                ? "Not scheduled"
                : order.getDeliveryDate().format(DATE_FORMATTER);

        return new OrderRowView(
                order.getId(),
                order.getCustomerName(),
                order.getContactPhone(),
                orderDate,
                deliveryDate,
                formatStatus(order.getStatus()),
                resolveBadgeClass(order.getStatus()),
                order.getStatus() == null
                        ? List.of()
                        : order.getStatus().allowedTransitions().stream()
                                .map(status -> new StatusOption(status.name(), formatStatus(status)))
                                .toList()
        );
    }

    public record StatusOption(String value, String label) {
    }

    private static String formatStatus(OrderStatus status) {
        if (status == null) {
            return "Unknown";
        }
        return switch (status) {
            case PENDING -> "Pending";
            case CONFIRMED -> "Confirmed";
            case IN_PRODUCTION -> "In Production";
            case READY -> "Ready";
            case DELIVERED -> "Delivered";
            case CANCELLED -> "Cancelled";
        };
    }

    private static String resolveBadgeClass(OrderStatus status) {
        if (status == null) {
            return "badge";
        }
        return switch (status) {
            case PENDING -> "badge badge-review";
            case CONFIRMED -> "badge badge-info";
            case IN_PRODUCTION -> "badge badge-review";
            case READY, DELIVERED -> "badge badge-active";
            case CANCELLED -> "badge badge-suspended";
        };
    }
}
