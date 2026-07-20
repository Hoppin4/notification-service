package org.example.notificationservice.dto;

import lombok.*;
import org.example.notificationservice.enums.enums;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRequest {

    private UUID templateId;

    private enums.NotificationChannel channel;

    private List<Long> customerIds;

    private Map<Integer, String> parameters;
}