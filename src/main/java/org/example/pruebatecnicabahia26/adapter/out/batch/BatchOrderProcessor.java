package org.example.pruebatecnicabahia26.adapter.out.batch;

import org.example.pruebatecnicabahia26.adapter.out.persistence.OrderEntity;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class BatchOrderProcessor implements ItemProcessor<OrderEntity, OrderEntity> {

    @Override
    public OrderEntity process(OrderEntity item) {
        if (item.getQuantity() % 5 == 0) {
            item.setStatus(OrderStatus.FAILED);
        } else {
            item.setStatus(OrderStatus.PROCESSED);
        }
        return item;
    }
}
