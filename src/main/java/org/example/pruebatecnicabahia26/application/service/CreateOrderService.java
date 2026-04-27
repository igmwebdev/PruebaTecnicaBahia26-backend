package org.example.pruebatecnicabahia26.application.service;

import org.example.pruebatecnicabahia26.application.port.in.CreateOrderCommand;
import org.example.pruebatecnicabahia26.application.port.in.CreateOrderUseCase;
import org.example.pruebatecnicabahia26.application.port.out.OrderRepositoryPort;
import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public CreateOrderService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order create(CreateOrderCommand command) {
        validate(command);

        Order order = new Order(
                null,
                command.getCustomerName().trim(),
                command.getProduct().trim(),
                command.getQuantity(),
                OrderStatus.NEW,
                LocalDateTime.now()
        );

        return orderRepositoryPort.save(order);
    }

    private void validate(CreateOrderCommand command) {
        if (command.getCustomerName() == null || command.getCustomerName().trim().isEmpty()) {
            throw new IllegalArgumentException("customerName is required");
        }
        if (command.getProduct() == null || command.getProduct().trim().isEmpty()) {
            throw new IllegalArgumentException("product is required");
        }
        if (command.getQuantity() <= 0) {
            throw new IllegalArgumentException("quantity must be greater than 0");
        }
    }
}
