package org.example.pruebatecnicabahia26.application.port.out;

import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;

import java.util.List;

public interface OrderRepositoryPort {

    Order save(Order order);

    List<Order> findAll();

    List<Order> findByStatus(OrderStatus status);
}
