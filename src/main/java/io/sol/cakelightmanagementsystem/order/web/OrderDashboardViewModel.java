package io.sol.cakelightmanagementsystem.order.web;

import io.sol.cakelightmanagementsystem.notification.web.NotificationItemView;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderDashboardViewModel(
        String brand,
        String brandMark,
        String userName,
        String userRole,
        String userInitials,
        String activeNav,
        String recordCount,
        boolean canCreate,
        boolean canEdit,
        boolean canDelete,
        boolean canProcess,
        boolean canConfirm,
        String feedbackMessage,
        List<StatusStat> stats,
        List<OrderRowView> dueOrders,
        List<OrderRowView> readyOrders,
        List<OrderRowView> allOrders,
        String activeRange,
        String rangeLabel,
        LocalDate fromDate,
        LocalDate toDate,
        String activeStatus,
        long unreadNotificationCount,
        List<NotificationItemView> notifications
) {
    public OrderDashboardViewModel(
            String brand,
            String brandMark,
            String userName,
            String userRole,
            String userInitials,
            String activeNav,
            String recordCount,
            boolean canCreate,
            boolean canEdit,
            boolean canDelete,
            boolean canProcess,
            String feedbackMessage,
            List<StatusStat> stats,
            List<OrderRowView> orders
    ) {
        this(
                brand, brandMark, userName, userRole, userInitials, activeNav, recordCount,
                canCreate, canEdit, canDelete, canProcess, false, feedbackMessage, stats,
                orders, List.of(), orders, "today", "Today", LocalDate.now(), LocalDate.now(), null,
                0, List.of()
        );
    }

    public List<OrderRowView> orders() {
        return allOrders != null && !allOrders.isEmpty() ? allOrders : (dueOrders != null ? dueOrders : List.of());
    }

    public record StatusStat(
            String label,
            OrderStatus status,
            long count,
            String badgeClass,
            boolean isActive,
            String filterUrl
    ) {
        public StatusStat(String label, long count, String badgeClass) {
            this(label, null, count, badgeClass, false, "#");
        }
    }
}
