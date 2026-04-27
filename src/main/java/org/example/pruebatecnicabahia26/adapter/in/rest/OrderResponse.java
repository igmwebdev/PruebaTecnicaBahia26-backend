package org.example.pruebatecnicabahia26.adapter.in.rest;

import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;

import java.time.LocalDateTime;

public class OrderResponse {

    private final Long id;
    private final String customerName;
    private final String product;
    private final int quantity;
    private final OrderStatus status;
    private final LocalDateTime createdAt;

    public OrderResponse(Long id, String customerName, String product, int quantity, OrderStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getProduct(),
                order.getQuantity(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
