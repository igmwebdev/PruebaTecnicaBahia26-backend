package org.example.pruebatecnicabahia26.application.service;

import org.example.pruebatecnicabahia26.application.port.in.GetOrdersUseCase;
import org.example.pruebatecnicabahia26.application.port.out.OrderRepositoryPort;
import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetOrdersService implements GetOrdersUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public GetOrdersService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public List<Order> getOrders(OrderStatus status) {
        if (status == null) {
            return orderRepositoryPort.findAll();
        }
        return orderRepositoryPort.findByStatus(status);
    }
}
