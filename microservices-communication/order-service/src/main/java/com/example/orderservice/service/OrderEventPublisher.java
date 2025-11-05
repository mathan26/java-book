package com.example.orderservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishOrderEvent(String eventType, Long userId, Long orderId, String message) {
        Map<String, Object> event = new HashMap<>();
        event.put("eventType", eventType);
        event.put("userId", userId);
        event.put("orderId", orderId);
        event.put("message", message);
        event.put("timestamp", java.time.LocalDateTime.now());

        log.info("Publishing order event: {}", event);
        rabbitTemplate.convertAndSend("order.events", event);
    }
}

