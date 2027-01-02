package io.sol.cakelightmanagementsystem.order.web;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.List;

public record OrderRowView(
        Long id,
        String customerName,
        String contactPhone,
        String cakeDetails,
        String priceFormatted,
        String depositFormatted,
        String orderDateFormatted,
        String deliveryDateFormatted,
        String statusDisplayName,
        String statusBadgeClass,
        boolean isOverdue,
        List<StatusOption> nextStatuses,
        String statusValue,
        String balanceFormatted,
        boolean balanceCleared,
        boolean canUndo
) {
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    public OrderRowView(
            Long id,
            String customerName,
            String contactPhone,
            String orderDateFormatted,
            String deliveryDateFormatted,
            String statusDisplayName,
            String statusBadgeClass,
            List<StatusOption> nextStatuses
    ) {
        this(id, customerName, contactPhone, "", "—", "—", orderDateFormatted, deliveryDateFormatted,
                statusDisplayName, statusBadgeClass, false, nextStatuses, "", "—", false, false);
    }

    public OrderRowView(
            Long id,
            String customerName,
            String contactPhone,
            String cakeDetails,
            String priceFormatted,
            String depositFormatted,
            String orderDateFormatted,
            String deliveryDateFormatted,
            String statusDisplayName,
            String statusBadgeClass,
            boolean isOverdue,
            List<StatusOption> nextStatuses
    ) {
        this(id, customerName, contactPhone, cakeDetails, priceFormatted, depositFormatted,
                orderDateFormatted, deliveryDateFormatted, statusDisplayName, statusBadgeClass,
                isOverdue, nextStatuses, "", "—", false, false);
    }

    public OrderRowView(
            Long id,
            String customerName,
            String contactPhone,
            String cakeDetails,
            String orderDateFormatted,
            String deliveryDateFormatted,
            String statusDisplayName,
            String statusBadgeClass,
            boolean isOverdue,
            List<StatusOption> nextStatuses
    ) {
        this(id, customerName, contactPhone, cakeDetails, "—", "—", orderDateFormatted, deliveryDateFormatted,
                statusDisplayName, statusBadgeClass, isOverdue, nextStatuses, "", "—", false, false);
    }

    public static OrderRowView fromDomain(Order order) {
        return fromDomain(order, LocalDate.now());
    }

    public static OrderRowView fromDomain(Order order, LocalDate today) {
        String orderDate = order.getOrderDate() == null
                ? "-"
                : order.getOrderDate().format(DATE_FORMATTER);
        String deliveryDate = order.getDeliveryDate() == null
                ? "Not scheduled"
                : order.getDeliveryDate().format(DATE_FORMATTER);

        LocalDate dueDate = order.getDueDate();
        boolean overdue = dueDate != null
                && dueDate.isBefore(today)
                && order.getStatus() != OrderStatus.READY
                && order.getStatus() != OrderStatus.DELIVERED
                && order.getStatus() != OrderStatus.CANCELLED;

        return new OrderRowView(
                order.getId(),
                order.getCustomerName(),
                order.getContactPhone(),
                order.getCakeDetails() != null ? order.getCakeDetails() : "",
                formatPrice(order.getPrice()),
                formatPrice(order.getDeposit()),
                orderDate,
                deliveryDate,
                formatStatus(order.getStatus()),
                resolveBadgeClass(order.getStatus()),
                overdue,
                order.getStatus() == null
                        ? List.of()
                        : order.getStatus().allowedTransitions().stream()
                                .map(status -> new StatusOption(status.name(), formatStatus(status)))
                                .toList(),
                order.getStatus() == null ? "" : order.getStatus().name(),
                order.isBalanceSettled() ? "Cleared" : formatPrice(order.getBalance()),
                order.isBalanceSettled(),
                order.getPreviousStatus() != null
        );
    }

    private static String formatPrice(BigDecimal price) {
        if (price == null) {
            return "—";
        }
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
        formatter.setMinimumFractionDigits(0);
        formatter.setMaximumFractionDigits(2);
        return "UGX " + formatter.format(price);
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
