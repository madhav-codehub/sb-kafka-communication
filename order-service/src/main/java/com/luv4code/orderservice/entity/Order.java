package com.luv4code.orderservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_tbl")
public class Order {
    @Id
    private String orderId;
    private String customerId;
    private String customerName;
    private String customerEmail;
    private double amount;
    private String status;
    private LocalDateTime createdAt;
}
