package com.luv4code.orderservice.controller;

import com.luv4code.orderservice.dto.OrderRequest;
import com.luv4code.orderservice.event.OrderPlacedEvent;
import com.luv4code.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<OrderPlacedEvent> createOrder(@RequestBody OrderRequest request) {
        OrderPlacedEvent placedEvent = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(placedEvent);
    }
}
