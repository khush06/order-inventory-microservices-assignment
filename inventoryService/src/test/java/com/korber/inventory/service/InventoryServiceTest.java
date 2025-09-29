package com.korber.inventory.service;

import com.korber.inventory.dto.InventoryBatchDto;
import com.korber.inventory.entity.InventoryBatch;
import com.korber.inventory.factory.InventoryHandler;
import com.korber.inventory.factory.InventoryHandlerFactory;
import com.korber.inventory.repository.InventoryBatchRepository;
import com.korber.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    @InjectMocks
    private InventoryService inventoryService;
    @Mock
    private InventoryBatchRepository batchRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private InventoryHandlerFactory handlerFactory;
    @Mock
    private InventoryHandler handler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetBatchesForProduct() {
        InventoryBatch batch1 = InventoryBatch.builder()
                .id(1L)
                .batchNumber("BATCH-001")
                .quantity(50)
                .expiryDate(LocalDate.of(2025, 12, 31))
                .build();

        InventoryBatch batch2 = InventoryBatch.builder()
                .id(2L)
                .batchNumber("BATCH-002")
                .quantity(30)
                .expiryDate(LocalDate.of(2025, 10, 15))
                .build();

        when(batchRepository.findByProductIdOrderByExpiryDateAsc(101L))
                .thenReturn(List.of(batch2, batch1));

        List<InventoryBatchDto> result = inventoryService.getBatchesForProduct(101L);

        assertEquals(2, result.size());
        assertEquals("BATCH-002", result.get(0).getBatchNumber());
        assertEquals("BATCH-001", result.get(1).getBatchNumber());
    }
}

