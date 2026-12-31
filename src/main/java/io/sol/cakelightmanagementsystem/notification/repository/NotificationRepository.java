package io.sol.cakelightmanagementsystem.notification.repository;

import io.sol.cakelightmanagementsystem.notification.domain.Notification;
import io.sol.cakelightmanagementsystem.security.domain.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);

    long countByUserAndReadAtIsNull(User user);

    Optional<Notification> findByIdAndUser(Long id, User user);

    @Modifying
    @Query("UPDATE Notification n SET n.readAt = :readAt WHERE n.user = :user AND n.readAt IS NULL")
    void markAllAsReadForUser(@Param("user") User user, @Param("readAt") LocalDateTime readAt);
}
