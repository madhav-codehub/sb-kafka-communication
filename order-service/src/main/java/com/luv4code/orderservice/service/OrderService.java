package com.luv4code.orderservice.service;

import com.luv4code.orderservice.dto.OrderRequest;
import com.luv4code.orderservice.entity.Order;
import com.luv4code.orderservice.event.OrderPlacedEvent;
import com.luv4code.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    @Transactional
    public OrderPlacedEvent createOrder(OrderRequest request) {
        String orderId = UUID.randomUUID().toString();

        Order order = new Order();
        order.setOrderId(orderId);
        order.setCustomerId(request.getCustomerId());
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setAmount(request.getAmount());
        order.setStatus("PLACED");
        order.setCreatedAt(LocalDateTime.now());

        orderRepository.save(order);

        OrderPlacedEvent event = OrderPlacedEvent.builder()
                .orderId(orderId)
                .customerId(request.getCustomerId())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .amount(request.getAmount())
                .status("PLACED")
                .createdAt(LocalDateTime.now())
                .build();

        kafkaTemplate.send("order-placed", orderId, event);
        return event;
    }
}
