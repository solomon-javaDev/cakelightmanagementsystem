package io.sol.cakelightmanagementsystem.notification.controller;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;
import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.notification.web.NotificationSummaryResponse;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NotificationControllerTest {

    private final NotificationService notificationService = mock(NotificationService.class);
    private final UserRepository userRepository = mock(UserRepository.class);
    private final NotificationController notificationController =
            new NotificationController(notificationService, userRepository);

    @Test
    void shouldReturnNotificationsForCurrentUser() {
        User user = User.builder().id(1L).email("staff@cakelight.com").build();
        Authentication auth = new UsernamePasswordAuthenticationToken("staff@cakelight.com", "pass");

        Notification notif = Notification.builder()
                .id(1L)
                .orderId(42L)
                .event("ORDER_CREATED")
                .message("Order #42 created.")
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        when(userRepository.findByEmail("staff@cakelight.com")).thenReturn(Optional.of(user));
        when(notificationService.getUnreadCount(user)).thenReturn(1L);
        when(notificationService.getRecentNotifications(user, 10)).thenReturn(List.of(notif));

        ResponseEntity<NotificationSummaryResponse> response = notificationController.getNotifications(auth);

        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().unreadCount());
        assertEquals(1, response.getBody().items().size());
        assertEquals("Order #42 created.", response.getBody().items().getFirst().message());
    }

    @Test
    void shouldOpenNotificationAndRedirectToOrder() {
        User user = User.builder().id(1L).email("staff@cakelight.com").build();
        Authentication auth = new UsernamePasswordAuthenticationToken("staff@cakelight.com", "pass");

        Notification notif = Notification.builder()
                .id(5L)
                .orderId(99L)
                .readAt(LocalDateTime.now())
                .build();

        when(userRepository.findByEmail("staff@cakelight.com")).thenReturn(Optional.of(user));
        when(notificationService.markAsRead(5L, user)).thenReturn(Optional.of(notif));

        String redirect = notificationController.openNotification(5L, auth);

        assertEquals("redirect:/orders?highlight=99#order-99", redirect);
    }
}
