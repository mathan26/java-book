package com.example.notificationservice.service;

import com.example.notificationservice.entity.Notification;
import com.example.notificationservice.entity.NotificationStatus;
import com.example.notificationservice.entity.NotificationType;
import com.example.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    @Transactional
    public void sendNotification(Long userId, Long orderId, NotificationType type, String message) {
        log.info("Sending notification: userId={}, orderId={}, type={}", userId, orderId, type);

        Notification notification = Notification.builder()
                .userId(userId)
                .orderId(orderId)
                .type(type)
                .message(message)
                .status(NotificationStatus.PENDING)
                .build();

        notification = notificationRepository.save(notification);

        // Simulate sending notification (email, SMS, push notification)
        try {
            simulateNotificationSending(notification);
            notification.setStatus(NotificationStatus.SENT);
            log.info("Notification sent successfully: {}", notification.getId());
        } catch (Exception e) {
            notification.setStatus(NotificationStatus.FAILED);
            log.error("Failed to send notification: {}", notification.getId(), e);
        }

        notificationRepository.save(notification);
    }

    @RabbitListener(queues = "order.events")
    public void handleOrderEvent(Map<String, Object> event) {
        log.info("Received order event: {}", event);
        
        String eventType = (String) event.get("eventType");
        Long userId = Long.valueOf(event.get("userId").toString());
        Long orderId = Long.valueOf(event.get("orderId").toString());

        switch (eventType) {
            case "ORDER_CREATED":
                sendNotification(userId, orderId, NotificationType.ORDER_CREATED,
                        "Your order #" + orderId + " has been created successfully");
                break;
            case "ORDER_CONFIRMED":
                sendNotification(userId, orderId, NotificationType.ORDER_CONFIRMED,
                        "Your order #" + orderId + " has been confirmed");
                break;
            case "ORDER_CANCELLED":
                sendNotification(userId, orderId, NotificationType.ORDER_CANCELLED,
                        "Your order #" + orderId + " has been cancelled");
                break;
            case "PAYMENT_SUCCESS":
                sendNotification(userId, orderId, NotificationType.PAYMENT_SUCCESS,
                        "Payment for order #" + orderId + " was successful");
                break;
            case "PAYMENT_FAILED":
                sendNotification(userId, orderId, NotificationType.PAYMENT_FAILED,
                        "Payment for order #" + orderId + " failed");
                break;
            default:
                log.warn("Unknown event type: {}", eventType);
        }
    }

    private void simulateNotificationSending(Notification notification) {
        // Simulate sending notification
        // In real scenario, this would send email, SMS, or push notification
        log.info("Sending {} notification to user {}: {}", 
                notification.getType(), notification.getUserId(), notification.getMessage());
        // Simulate network delay
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

