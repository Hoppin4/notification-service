package org.example.notificationservice.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import org.example.notificationservice.entity.Notification;
import org.springframework.stereotype.Service;

@Service
public class PushNotificationService {

    public void send(String token, Notification notification) throws FirebaseMessagingException {

        Message message = Message.builder()
                .setToken(token)
                .setNotification(
                        com.google.firebase.messaging.Notification.builder()
                                .setTitle(notification.getTitle())
                                .setBody(notification.getContent())
                                .build()
                )
                .build();

        String response = FirebaseMessaging.getInstance().send(message);

        System.out.println("Message sent: " + response);
    }
}
