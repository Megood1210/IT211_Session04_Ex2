package com.bai2.controller;

import com.bai2.model.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        order.setOrderId(UUID.randomUUID().toString());

        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }
}