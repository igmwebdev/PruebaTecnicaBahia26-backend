package org.example.pruebatecnicabahia26;

import org.example.pruebatecnicabahia26.adapter.out.persistence.SpringDataOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderManagementApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SpringDataOrderRepository orderRepository;

    @BeforeEach
    void cleanUp() {
        orderRepository.deleteAll();
    }

    @Test
    void shouldCreateAndFilterOrders() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"Laura\",\"product\":\"Monitor\",\"quantity\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("NEW"))
                .andExpect(jsonPath("$.customerName").value("Laura"));

        mockMvc.perform(get("/api/orders").param("status", "NEW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].product").value("Monitor"))
                .andExpect(jsonPath("$[0].status").value("NEW"));
    }

    @Test
    void shouldProcessNewOrdersInBatch() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"Mario\",\"product\":\"Keyboard\",\"quantity\":3}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"Sara\",\"product\":\"Mouse\",\"quantity\":5}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/batch/orders/process"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.executionId").isNumber());

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("PROCESSED"))
                .andExpect(jsonPath("$[1].status").value("FAILED"));
    }
}
