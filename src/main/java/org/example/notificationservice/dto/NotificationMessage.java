package org.example.notificationservice.dto;

import lombok.*;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationMessage implements Serializable {

    private UUID notificationId;

    private List<UUID> targetIds;

    private int retryCount;

}
