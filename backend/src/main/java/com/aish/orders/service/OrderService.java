package com.aish.orders.service;

import com.aish.orders.domain.OrderEntity;
import com.aish.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public OrderEntity create(OrderEntity order, String userId) {
        order.setUserId(userId);
        order.setStatus("CREATED");
        return repo.save(order);
    }

    public Optional<OrderEntity> find(UUID id) {
        return repo.findById(id);
    }
}
