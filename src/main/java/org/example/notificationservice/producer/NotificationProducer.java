package org.example.notificationservice.producer;

import lombok.RequiredArgsConstructor;
import org.example.notificationservice.config.RabbitConfig;
import org.example.notificationservice.dto.NotificationMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publish(NotificationMessage message) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE_NAME,
                RabbitConfig.PUSH_ROUTING_KEY,
                message
        );    }
}