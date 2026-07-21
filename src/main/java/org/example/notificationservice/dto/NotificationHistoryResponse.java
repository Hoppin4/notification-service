package org.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.notificationservice.enums.enums;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NotificationHistoryResponse {

    private UUID id;
    private UUID notificationId;
    private Long customerId;
    private enums.NotificationHistoryStatus status;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
