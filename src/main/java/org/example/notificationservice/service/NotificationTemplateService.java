package org.example.notificationservice.service;

import org.example.notificationservice.dto.NotificationTemplateRequest;
import org.example.notificationservice.entity.NotificationTemplate;
import org.example.notificationservice.repository.NotificationTemplateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class NotificationTemplateService {
    private final NotificationTemplateRepository templateRepository;

    public NotificationTemplateService(NotificationTemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }


    public NotificationTemplate createTemplate(NotificationTemplateRequest request) {

        NotificationTemplate template = NotificationTemplate.builder()
                .code(request.getCode())
                .title(request.getTitle())
                .content(request.getContent())
                .channel(request.getChannel())
                .createdAt(LocalDateTime.now())
                .build();

        return templateRepository.save(template);
    }


    public List<NotificationTemplate> getAllTemplates() {
        return templateRepository.findAll();
    }


    public NotificationTemplate getTemplateById(UUID id) {
        return templateRepository.findById(id).orElseThrow(() -> new RuntimeException("Template not found"));
    }
}
