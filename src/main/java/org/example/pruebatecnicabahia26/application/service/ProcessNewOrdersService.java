package org.example.pruebatecnicabahia26.application.service;

import org.example.pruebatecnicabahia26.application.port.in.ProcessNewOrdersUseCase;
import org.example.pruebatecnicabahia26.application.port.out.OrderBatchLauncherPort;
import org.springframework.stereotype.Service;

@Service
public class ProcessNewOrdersService implements ProcessNewOrdersUseCase {

    private final OrderBatchLauncherPort orderBatchLauncherPort;

    public ProcessNewOrdersService(OrderBatchLauncherPort orderBatchLauncherPort) {
        this.orderBatchLauncherPort = orderBatchLauncherPort;
    }

    @Override
    public Long processNewOrders() {
        return orderBatchLauncherPort.launch();
    }
}
