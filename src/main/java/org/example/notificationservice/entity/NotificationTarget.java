package org.example.notificationservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.notificationservice.enums.enums;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "notification_targets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationTarget extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "notification_id", nullable = false)
    private Notification notification;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private enums.NotificationTargetStatus status;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

}