package org.example.notificationservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.notificationservice.enums.enums;

import java.util.UUID;

@Entity
@Table(name = "notification_history")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "notification_id", nullable = false)
    private Notification notification;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "id", nullable = false)
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private enums.NotificationHistoryStatus status;

    @Column(name="title")
    private String title;

    @Column(name="content")
    private String content;
}
