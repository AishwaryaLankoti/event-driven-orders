package com.aish.orders.controller;

import com.aish.orders.domain.OrderEntity;
import com.aish.orders.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderEntity> create(@RequestBody OrderEntity req) {
        // NOTE: In real app, userId from JWT; here mocked
        OrderEntity created = service.create(req, "demo-user");
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("{id}")
    public ResponseEntity<OrderEntity> get(@PathVariable UUID id) {
        Optional<OrderEntity> found = service.find(id);
        return found.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
