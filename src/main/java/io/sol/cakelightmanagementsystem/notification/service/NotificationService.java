package io.sol.cakelightmanagementsystem.notification.service;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;
import io.sol.cakelightmanagementsystem.notification.domain.NotificationEvent;
import io.sol.cakelightmanagementsystem.notification.repository.NotificationRepository;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public void notifyOrderAction(Long orderId, NotificationEvent event, String message, String actorEmail) {
        List<User> staffUsers = userRepository.findStaffUsersWithOrderAuthority();
        Long actorId = null;
        String actorName = actorEmail;

        if (actorEmail != null && !actorEmail.isBlank()) {
            Optional<User> actorOpt = userRepository.findByEmail(actorEmail);
            if (actorOpt.isPresent()) {
                User actor = actorOpt.get();
                actorId = actor.getId();
                actorName = actor.getFullName() != null && !actor.getFullName().isBlank() ? actor.getFullName() : actor.getEmail();
            }
        }

        Long finalActorId = actorId;
        String finalActorName = actorName;

        List<Notification> notifications = staffUsers.stream()
                .filter(u -> finalActorId == null || !u.getId().equals(finalActorId))
                .map(targetUser -> Notification.builder()
                        .orderId(orderId)
                        .event(event.name())
                        .message(message)
                        .user(targetUser)
                        .actorId(finalActorId)
                        .actorName(finalActorName)
                        .createdAt(LocalDateTime.now())
                        .build())
                .toList();

        if (!notifications.isEmpty()) {
            notificationRepository.saveAll(notifications);
            log.info("Saved {} notifications for order action {} on order #{}", notifications.size(), event, orderId);
        }
    }

    public List<Notification> getRecentNotifications(User user, int limit) {
        return notificationRepository.findByUserOrderByCreatedAtDesc(user, PageRequest.of(0, limit));
    }

    public long getUnreadCount(User user) {
        return notificationRepository.countByUserAndReadAtIsNull(user);
    }

    @Transactional
    public Optional<Notification> markAsRead(Long notificationId, User user) {
        return notificationRepository.findByIdAndUser(notificationId, user)
                .map(notification -> {
                    notification.markAsRead();
                    return notificationRepository.save(notification);
                });
    }

    @Transactional
    public void markAllAsRead(User user) {
        notificationRepository.markAllAsReadForUser(user, LocalDateTime.now());
    }
}
