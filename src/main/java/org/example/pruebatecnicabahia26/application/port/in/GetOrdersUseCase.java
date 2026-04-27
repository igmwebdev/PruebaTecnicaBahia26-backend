package org.example.pruebatecnicabahia26.application.port.in;

import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;

import java.util.List;

public interface GetOrdersUseCase {

    List<Order> getOrders(OrderStatus status);
}
