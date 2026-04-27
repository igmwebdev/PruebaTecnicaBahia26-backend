package org.example.pruebatecnicabahia26.adapter.out.persistence;

import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataOrderRepository extends JpaRepository<OrderEntity, Long> {

    List<OrderEntity> findByStatusOrderByCreatedAtAsc(OrderStatus status);
}
