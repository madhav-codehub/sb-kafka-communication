package com.luv4code.notificationservice.consumer;

import com.luv4code.orderservice.event.OrderPlacedEvent;
import com.luv4code.notificationservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationConsumer {
    private final EmailService emailService;

    @KafkaListener(topics = "order-placed", groupId = "notification-group")
    public void handleOrderPlaced(OrderPlacedEvent event) {
        try {
            System.out.println("📨 Received order event: " + event.getOrderId());
            emailService.sendOrderConfirmation(event);
        } catch (Exception e) {
            System.err.println("❌ Failed to send email for order " + event.getOrderId());
            throw e;
        }
    }
}
