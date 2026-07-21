package org.example.notificationservice.consumer;

import lombok.RequiredArgsConstructor;
import org.example.notificationservice.config.RabbitConfig;
import org.example.notificationservice.dto.NotificationMessage;
import org.example.notificationservice.entity.Customer;
import org.example.notificationservice.entity.Notification;
import org.example.notificationservice.entity.NotificationHistory;
import org.example.notificationservice.entity.NotificationTarget;
import org.example.notificationservice.enums.enums;
import org.example.notificationservice.repository.CustomerRepository;
import org.example.notificationservice.repository.NotificationHistoryRepository;
import org.example.notificationservice.repository.NotificationRepository;
import org.example.notificationservice.repository.NotificationTargetRepository;
import org.example.notificationservice.service.PushNotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationRepository notificationRepository;
    private final CustomerRepository customerRepository;
    private final PushNotificationService pushNotificationService;
    private final RabbitTemplate rabbitTemplate;
    private final NotificationTargetRepository notificationTargetRepository;
    private final NotificationHistoryRepository notificationHistoryRepository;

    @RabbitListener(queues = RabbitConfig.PUSH_QUEUE)
    public void consume(NotificationMessage message) {
        try {
            Notification notification = notificationRepository.findById(message.getNotificationId())
                    .orElseThrow(() -> new RuntimeException("Notification not found"));

            List<NotificationTarget> targets = notificationTargetRepository.findAllById(message.getTargetIds());

            for (NotificationTarget target : targets) {
                Optional<Customer> customer = customerRepository.findById(target.getCustomerId());
                if(customer.isEmpty()){
                    target.setStatus(enums.NotificationTargetStatus.UNKNOWN);
                    continue;
                }
                createNotificationHistory(notification,customer.get());
                pushNotificationService.send(customer.get().getToken(), notification);

                target.setStatus(enums.NotificationTargetStatus.SENT);
                target.setSentAt(LocalDateTime.now());
            }
            notificationTargetRepository.saveAll(targets);

        }catch(Exception e) {
            if (message.getRetryCount() >= 3) {
                rabbitTemplate.convertAndSend(
                        RabbitConfig.DEAD_EXCHANGE,
                        "dead",
                        message
                );
            } else {
                message.setRetryCount(message.getRetryCount() + 1);

                rabbitTemplate.convertAndSend(
                        RabbitConfig.RETRY_EXCHANGE,
                        "retry",
                        message
                );
            }
        }
    }
    public void createNotificationHistory(Notification notification,Customer customer){
        NotificationHistory history = new NotificationHistory();
        history.setStatus(enums.NotificationHistoryStatus.UNSEEN);
        history.setContent(notification.getContent());
        history.setTitle(notification.getTitle());
        history.setCustomer(customer);
        history.setNotification(notification);
        notificationHistoryRepository.save(history);
    }
}