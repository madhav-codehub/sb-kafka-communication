package com.luv4code.orderservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderPlacedEvent {
    private String orderId;
    private String customerId;
    private String customerName;
    private String customerEmail;
    private double amount;
    private String status;
    private LocalDateTime createdAt;
}
