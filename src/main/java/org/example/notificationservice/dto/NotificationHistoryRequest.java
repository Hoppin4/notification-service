package org.example.notificationservice.dto;

import lombok.Data;

@Data
public class NotificationHistoryRequest {
    private Long customerId;
    private int page;

}
