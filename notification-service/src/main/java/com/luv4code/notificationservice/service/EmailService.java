package com.luv4code.notificationservice.service;

import com.luv4code.orderservice.event.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendOrderConfirmation(OrderPlacedEvent event) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(event.getCustomerEmail());
        message.setSubject("Order confirmation - # - " + event.getOrderId());
        message.setText(buildEmailBody(event));

        mailSender.send(message);
        System.out.println("✅ Email send successfully  to " + event.getCustomerEmail());
    }

    private String buildEmailBody(OrderPlacedEvent event) {
        return """
                Dear %s,
                
                Thank you for your order!
                
                Order ID: %s
                Amount: ₹%.2f
                Status: %s
                Date: %s
                
                Your order has been placed successfully.
                
                Regards,
                E-commerce Team
                """.formatted(
                event.getCustomerName(),
                event.getOrderId(),
                event.getAmount(),
                event.getStatus(),
                event.getCreatedAt()
        );
    }

}
