package io.sol.cakelightmanagementsystem.notification.web;

import java.util.List;

public record NotificationSummaryResponse(
        long unreadCount,
        List<NotificationItemView> items
) {
}
