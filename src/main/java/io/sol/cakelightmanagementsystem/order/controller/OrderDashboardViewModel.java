package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public record OrderDashboardViewModel(
        String brand,
        String brandMark,
        String userName,
        String userRole,
        String userInitials,
        String activeNav,
        String recordCount,
        List<StatusStat> stats,
        List<OrderRowView> orders
) {
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    public record StatusStat(
            String label,
            long count,
            String badgeClass
    ) {}

    public record OrderRowView(
            Long id,
            String customerName,
            String contactPhone,
            String orderDateFormatted,
            String deliveryDateFormatted,
            OrderStatus status,
            String statusDisplayName,
            String statusBadgeClass
    ) {
        public static OrderRowView fromDomain(Order order) {
            String orderDateStr = order.getOrderDate() != null
                    ? order.getOrderDate().format(DATE_FORMATTER)
                    : "-";
            String deliveryDateStr = order.getDeliveryDate() != null
                    ? order.getDeliveryDate().format(DATE_FORMATTER)
                    : "Not scheduled";

            return new OrderRowView(
                    order.getId(),
                    order.getCustomerName(),
                    order.getContactPhone(),
                    orderDateStr,
                    deliveryDateStr,
                    order.getStatus(),
                    formatStatusName(order.getStatus()),
                    resolveBadgeClass(order.getStatus())
            );
        }

        private static String formatStatusName(OrderStatus status) {
            if (status == null) return "Unknown";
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
            if (status == null) return "badge";
            return switch (status) {
                case PENDING -> "badge badge-neutral";
                case CONFIRMED -> "badge badge-info";
                case IN_PRODUCTION -> "badge badge-accent";
                case READY -> "badge badge-success";
                case DELIVERED -> "badge badge-success";
                case CANCELLED -> "badge badge-danger";
            };
        }
    }
}
