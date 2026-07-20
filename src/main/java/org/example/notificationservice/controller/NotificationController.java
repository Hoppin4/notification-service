package org.example.notificationservice.controller;


import lombok.RequiredArgsConstructor;
import org.example.notificationservice.dto.NotificationRequest;
import org.example.notificationservice.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<String> createNotification(@RequestBody NotificationRequest request) {

        notificationService.createNotification(request);

        return ResponseEntity.accepted().body("Notification request received.");
    }
}
