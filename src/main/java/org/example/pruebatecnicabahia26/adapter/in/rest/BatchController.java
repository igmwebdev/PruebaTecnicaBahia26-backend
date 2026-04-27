package org.example.pruebatecnicabahia26.adapter.in.rest;

import org.example.pruebatecnicabahia26.application.port.in.ProcessNewOrdersUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batch/orders")
public class BatchController {

    private final ProcessNewOrdersUseCase processNewOrdersUseCase;

    public BatchController(ProcessNewOrdersUseCase processNewOrdersUseCase) {
        this.processNewOrdersUseCase = processNewOrdersUseCase;
    }

    @PostMapping("/process")
    public BatchExecutionResponse processNewOrders() {
        Long executionId = processNewOrdersUseCase.processNewOrders();
        return new BatchExecutionResponse(executionId, "Batch executed");
    }
}
