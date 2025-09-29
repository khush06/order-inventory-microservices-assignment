package com.korber.inventory.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.korber.inventory.dto.UpdateInventoryRequest;
import com.korber.inventory.entity.InventoryBatch;
import com.korber.inventory.entity.Product;
import com.korber.inventory.repository.InventoryBatchRepository;
import com.korber.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class InventoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryBatchRepository batchRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Product product;

    @BeforeEach
    void setup() {
        batchRepository.deleteAll();
        productRepository.deleteAll();

        product = Product.builder()
                .id(101L)
                .name("Milk")
                .type("Dairy")
                .build();
        productRepository.save(product);

        InventoryBatch batch1 = InventoryBatch.builder()
                .batchNumber("BATCH-001")
                .quantity(50)
                .expiryDate(LocalDate.of(2025, 12, 31))
                .product(product)
                .build();
        batchRepository.save(batch1);

        InventoryBatch batch2 = InventoryBatch.builder()
                .batchNumber("BATCH-002")
                .quantity(30)
                .expiryDate(LocalDate.of(2025, 10, 15))
                .product(product)
                .build();
        batchRepository.save(batch2);
    }

    @Test
    void testGetBatches() throws Exception {
        mockMvc.perform(get("/inventory/{productId}", 101L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].batchNumber").value("BATCH-002"))
                .andExpect(jsonPath("$[1].batchNumber").value("BATCH-001"));
    }

    @Test
    void testUpdateInventorySuccess() throws Exception {
        UpdateInventoryRequest request = UpdateInventoryRequest.builder()
                .productId(101L)
                .batchesToDeduct(Map.of("BATCH-001", 10, "BATCH-002", 5))
                .build();

        mockMvc.perform(post("/inventory/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Inventory Updated Successfully"));
    }

    @Test
    void testUpdateInventoryInsufficientQuantity() throws Exception {
        UpdateInventoryRequest request = UpdateInventoryRequest.builder()
                .productId(101L)
                .batchesToDeduct(Map.of("BATCH-001", 1000))
                .build();

        mockMvc.perform(post("/inventory/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Error: Invalid Quantity"));
    }
}