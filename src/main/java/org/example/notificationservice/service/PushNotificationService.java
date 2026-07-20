package org.example.notificationservice.service;

import org.example.notificationservice.entity.Notification;
import org.springframework.stereotype.Service;

@Service
public class PushNotificationService {

    public void send(String token, Notification notification) {

        System.out.println("Sending push...");
        System.out.println("Token: " + token);
        System.out.println("Title: " + notification.getTitle());
        System.out.println("Content: " + notification.getContent());

    }
}
