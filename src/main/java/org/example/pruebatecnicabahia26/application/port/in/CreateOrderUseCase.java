package org.example.pruebatecnicabahia26.application.port.in;

import org.example.pruebatecnicabahia26.domain.model.Order;

public interface CreateOrderUseCase {

    Order create(CreateOrderCommand command);
}
