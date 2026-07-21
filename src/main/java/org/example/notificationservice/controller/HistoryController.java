package org.example.notificationservice.controller;


import lombok.RequiredArgsConstructor;
import org.example.notificationservice.dto.NotificationHistoryRequest;
import org.example.notificationservice.dto.NotificationHistoryResponse;
import org.example.notificationservice.service.NotificationHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/history")
@RequiredArgsConstructor
public class HistoryController {
    private final NotificationHistoryService notificationHistoryService;

    @PostMapping
    public List<NotificationHistoryResponse> getHistory(@RequestBody NotificationHistoryRequest request) {
        return notificationHistoryService.getHistory(request);
    }
}
