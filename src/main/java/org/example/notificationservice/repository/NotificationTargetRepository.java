package org.example.notificationservice.repository;

import org.example.notificationservice.entity.Notification;
import org.example.notificationservice.entity.NotificationTarget;
import org.example.notificationservice.enums.enums;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NotificationTargetRepository extends JpaRepository<NotificationTarget, UUID> {
    List<NotificationTarget> findByNotificationIdAndStatus(
            UUID notificationId,
            enums.NotificationTargetStatus status,
            Pageable pageable
    );
}
