package org.example.notificationservice.service;

import lombok.RequiredArgsConstructor;
import org.example.notificationservice.dto.NotificationMessage;
import org.example.notificationservice.dto.NotificationRequest;
import org.example.notificationservice.entity.Notification;
import org.example.notificationservice.entity.NotificationTarget;
import org.example.notificationservice.entity.NotificationTemplate;
import org.example.notificationservice.enums.enums;
import org.example.notificationservice.producer.NotificationProducer;
import org.example.notificationservice.repository.NotificationRepository;
import org.example.notificationservice.repository.NotificationTargetRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationProducer notificationProducer;
    private final NotificationTemplateService templateService;
    private final ObjectMapper objectMapper;
    private final NotificationTargetRepository notificationTargetRepository;

    public UUID createNotification(NotificationRequest request) {
        NotificationTemplate template = templateService.getTemplateById(request.getTemplateId());

        if(template == null){
            return null;
        }

        String content = template.getContent();
        String title = template.getTitle();

        if (request.getParameters() != null) {
            for (Map.Entry<Integer, String> param : request.getParameters().entrySet()) {
                content = content.replace(
                        "{" + param.getKey() + "}",
                        param.getValue()
                );
                title = title.replace(
                        "{" + param.getKey() + "}",
                        param.getValue()
                );
            }
        }

        Notification notification = Notification.builder()
                .title(title)
                .content(content)
                .channel(template.getChannel())
                .parameters(mapParametersToString(request.getParameters()))
                .status(enums.NotificationStatus.PENDING)
                .build();

        notification = notificationRepository.save(notification);

        List<UUID> targetIds = createNotificationTargets(notification, request.getCustomerIds());

        int batchSize = 1000;

        for(int i = 0; i < targetIds.size(); i += batchSize){
            List<UUID> batch = new ArrayList<>(targetIds.subList(i, Math.min(i + batchSize, targetIds.size())));
            NotificationMessage message = NotificationMessage.builder()
                            .notificationId(notification.getId())
                            .targetIds(batch)
                            .build();

            notificationProducer.publish(message);
        }
        return notification.getId();
    }

    private String mapParametersToString(Map<Integer, String> parameters) {
        return objectMapper.writeValueAsString(parameters);
    }

    private List<UUID> createNotificationTargets(Notification notification, List<Long> customerIds) {

        List<NotificationTarget> targets = customerIds.stream()
                .map(customerId -> NotificationTarget.builder()
                        .notification(notification)
                        .customerId(customerId)
                        .status(enums.NotificationTargetStatus.PENDING)
                        .build()
                )
                .toList();


        List<NotificationTarget> savedTargets =
                notificationTargetRepository.saveAll(targets);


        return savedTargets.stream().map(NotificationTarget::getId).toList();
    }
}