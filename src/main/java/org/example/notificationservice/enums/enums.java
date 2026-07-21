package org.example.notificationservice.enums;

public class enums {
    public enum NotificationChannel {
        EMAIL,
        SMS,
        PUSH
    }
    public enum NotificationStatus {
        PENDING,
        PROCESSING,
        COMPLETED,
        FAILED
    }
    public enum NotificationTargetStatus {
        PENDING,
        PROCESSING,
        SENT,
        FAILED,
        UNKNOWN
    }
    public enum NotificationHistoryStatus {
        DELETED,
        UNSEEN,
        SEEN
    }
}
