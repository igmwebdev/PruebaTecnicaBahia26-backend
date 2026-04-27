package org.example.pruebatecnicabahia26.adapter.out.persistence;

import org.example.pruebatecnicabahia26.application.port.out.OrderRepositoryPort;
import org.example.pruebatecnicabahia26.domain.model.Order;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final SpringDataOrderRepository springDataOrderRepository;

    public OrderRepositoryAdapter(SpringDataOrderRepository springDataOrderRepository) {
        this.springDataOrderRepository = springDataOrderRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity saved = springDataOrderRepository.save(OrderEntityMapper.toEntity(order));
        return OrderEntityMapper.toDomain(saved);
    }

    @Override
    public List<Order> findAll() {
        return springDataOrderRepository.findAll()
                .stream()
                .map(OrderEntityMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> findByStatus(OrderStatus status) {
        return springDataOrderRepository.findByStatusOrderByCreatedAtAsc(status)
                .stream()
                .map(OrderEntityMapper::toDomain)
                .collect(Collectors.toList());
    }
}
