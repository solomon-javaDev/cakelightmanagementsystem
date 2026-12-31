package io.sol.cakelightmanagementsystem.notification.web;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record NotificationItemView(
        Long id,
        Long orderId,
        String event,
        String message,
        String createdAtFormatted,
        String timeAgo,
        boolean read
) {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("dd MMM, HH:mm");

    public static NotificationItemView fromDomain(Notification notification) {
        return new NotificationItemView(
                notification.getId(),
                notification.getOrderId(),
                notification.getEvent(),
                notification.getMessage(),
                notification.getCreatedAt() != null ? notification.getCreatedAt().format(TIME_FORMATTER) : "",
                formatTimeAgo(notification.getCreatedAt()),
                notification.isRead()
        );
    }

    private static String formatTimeAgo(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        Duration duration = Duration.between(dateTime, LocalDateTime.now());
        long seconds = duration.getSeconds();
        if (seconds < 60) {
            return "just now";
        }
        long minutes = duration.toMinutes();
        if (minutes < 60) {
            return minutes + "m ago";
        }
        long hours = duration.toHours();
        if (hours < 24) {
            return hours + "h ago";
        }
        long days = duration.toDays();
        return days + "d ago";
    }
}
