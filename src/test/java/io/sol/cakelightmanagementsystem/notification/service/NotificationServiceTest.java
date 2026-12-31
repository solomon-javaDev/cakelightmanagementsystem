package io.sol.cakelightmanagementsystem.notification.service;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;
import io.sol.cakelightmanagementsystem.notification.domain.NotificationEvent;
import io.sol.cakelightmanagementsystem.notification.repository.NotificationRepository;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

    private final NotificationRepository notificationRepository = mock(NotificationRepository.class);
    private final UserRepository userRepository = mock(UserRepository.class);
    private final NotificationService notificationService =
            new NotificationService(notificationRepository, userRepository);

    @Test
    void shouldNotifyOtherStaffUsersExceptActor() {
        User baker = User.builder().id(1L).email("baker@cakelight.com").fullName("Baker Brenda").build();
        User manager = User.builder().id(2L).email("manager@cakelight.com").fullName("Manager Martha").build();
        User owner = User.builder().id(3L).email("owner@cakelight.com").fullName("Owner Sam").build();

        when(userRepository.findStaffUsersWithOrderAuthority()).thenReturn(List.of(baker, manager, owner));
        when(userRepository.findByEmail("baker@cakelight.com")).thenReturn(Optional.of(baker));

        notificationService.notifyOrderAction(
                100L,
                NotificationEvent.ORDER_CREATED,
                "Order #100 created for Mwesigwa.",
                "baker@cakelight.com"
        );

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<Notification>> captor = ArgumentCaptor.forClass(List.class);
        verify(notificationRepository).saveAll(captor.capture());

        List<Notification> saved = captor.getValue();
        assertEquals(2, saved.size());
        assertTrue(saved.stream().noneMatch(n -> n.getUser().getId().equals(1L)), "Actor should not receive notification");
        assertTrue(saved.stream().anyMatch(n -> n.getUser().getId().equals(2L)), "Manager should receive notification");
        assertTrue(saved.stream().anyMatch(n -> n.getUser().getId().equals(3L)), "Owner should receive notification");

        Notification sample = saved.getFirst();
        assertEquals(100L, sample.getOrderId());
        assertEquals("ORDER_CREATED", sample.getEvent());
        assertEquals("Order #100 created for Mwesigwa.", sample.getMessage());
        assertEquals(1L, sample.getActorId());
        assertEquals("Baker Brenda", sample.getActorName());
        assertNull(sample.getReadAt());
    }

    @Test
    void shouldMarkNotificationAsRead() {
        User user = User.builder().id(2L).email("manager@cakelight.com").build();
        Notification notification = Notification.builder()
                .id(10L)
                .orderId(55L)
                .user(user)
                .event("MARKED_READY")
                .message("Order #55 marked Ready.")
                .createdAt(LocalDateTime.now())
                .build();

        when(notificationRepository.findByIdAndUser(10L, user)).thenReturn(Optional.of(notification));
        when(notificationRepository.save(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));

        Optional<Notification> result = notificationService.markAsRead(10L, user);

        assertTrue(result.isPresent());
        assertTrue(result.get().isRead());
        assertNotNull(result.get().getReadAt());
        verify(notificationRepository).save(notification);
    }

    @Test
    void shouldCountUnreadNotifications() {
        User user = User.builder().id(2L).build();
        when(notificationRepository.countByUserAndReadAtIsNull(user)).thenReturn(4L);

        long unread = notificationService.getUnreadCount(user);
        assertEquals(4L, unread);
    }
}
