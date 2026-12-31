package io.sol.cakelightmanagementsystem.notification.controller;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;
import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.notification.web.NotificationItemView;
import io.sol.cakelightmanagementsystem.notification.web.NotificationSummaryResponse;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    @GetMapping("/orders/notifications")
    @ResponseBody
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public ResponseEntity<NotificationSummaryResponse> getNotifications(Authentication authentication) {
        User user = getCurrentUser(authentication);
        if (user == null) {
            return ResponseEntity.ok(new NotificationSummaryResponse(0, List.of()));
        }

        long unreadCount = notificationService.getUnreadCount(user);
        List<NotificationItemView> items = notificationService.getRecentNotifications(user, 10).stream()
                .map(NotificationItemView::fromDomain)
                .toList();

        return ResponseEntity.ok(new NotificationSummaryResponse(unreadCount, items));
    }

    @GetMapping("/orders/notifications/{id}/open")
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public String openNotification(@PathVariable Long id, Authentication authentication) {
        User user = getCurrentUser(authentication);
        if (user != null) {
            return notificationService.markAsRead(id, user)
                    .map(notification -> "redirect:/orders?highlight=" + notification.getOrderId() + "#order-" + notification.getOrderId())
                    .orElse("redirect:/orders");
        }
        return "redirect:/orders";
    }

    @PostMapping("/orders/notifications/{id}/read")
    @ResponseBody
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id, Authentication authentication) {
        User user = getCurrentUser(authentication);
        if (user != null) {
            notificationService.markAsRead(id, user);
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping("/orders/notifications/mark-all-read")
    @ResponseBody
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public ResponseEntity<Void> markAllAsRead(Authentication authentication) {
        User user = getCurrentUser(authentication);
        if (user != null) {
            notificationService.markAllAsRead(user);
        }
        return ResponseEntity.ok().build();
    }

    private User getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        return userRepository.findByEmail(authentication.getName()).orElse(null);
    }
}
