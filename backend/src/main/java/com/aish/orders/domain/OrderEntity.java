package com.aish.orders.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class OrderEntity {
    @Id
    @GeneratedValue
    private UUID id;
    private String product;
    private int quantity;
    private String userId;
    private String status; // CREATED, PAID

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
