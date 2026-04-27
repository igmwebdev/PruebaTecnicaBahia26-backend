package org.example.pruebatecnicabahia26.adapter.in.rest;

import org.example.pruebatecnicabahia26.application.port.in.CreateOrderCommand;
import org.example.pruebatecnicabahia26.application.port.in.CreateOrderUseCase;
import org.example.pruebatecnicabahia26.application.port.in.GetOrdersUseCase;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrdersUseCase getOrdersUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase, GetOrdersUseCase getOrdersUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrdersUseCase = getOrdersUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        return OrderResponse.from(
                createOrderUseCase.create(
                        new CreateOrderCommand(request.getCustomerName(), request.getProduct(), request.getQuantity())
                )
        );
    }

    @GetMapping
    public List<OrderResponse> getOrders(@RequestParam(required = false) OrderStatus status) {
        return getOrdersUseCase.getOrders(status)
                .stream()
                .map(OrderResponse::from)
                .collect(Collectors.toList());
    }
}
