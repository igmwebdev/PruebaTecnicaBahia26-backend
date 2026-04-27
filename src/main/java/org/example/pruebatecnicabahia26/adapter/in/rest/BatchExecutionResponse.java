package org.example.pruebatecnicabahia26.adapter.in.rest;

public class BatchExecutionResponse {

    private final Long executionId;
    private final String message;

    public BatchExecutionResponse(Long executionId, String message) {
        this.executionId = executionId;
        this.message = message;
    }

    public Long getExecutionId() {
        return executionId;
    }

    public String getMessage() {
        return message;
    }
}
