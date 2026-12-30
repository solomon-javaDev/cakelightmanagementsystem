package io.sol.cakelightmanagementsystem.order.web;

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
    public record StatusStat(
            String label,
            long count,
            String badgeClass
    ) {
    }
}
