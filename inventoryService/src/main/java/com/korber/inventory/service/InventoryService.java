package com.korber.inventory.service;

import com.korber.inventory.dto.InventoryBatchDto;
import com.korber.inventory.dto.UpdateInventoryRequest;
import com.korber.inventory.entity.InventoryBatch;
import com.korber.inventory.entity.Product;
import com.korber.inventory.factory.InventoryHandlerFactory;
import com.korber.inventory.repository.InventoryBatchRepository;
import com.korber.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InventoryService {
    private final InventoryBatchRepository batchRepository;
    private final InventoryHandlerFactory handlerFactory;
    private final ProductRepository productRepository;

    public InventoryService(InventoryBatchRepository batchRepository, InventoryHandlerFactory handlerFactory, ProductRepository productRepository) {
        this.batchRepository = batchRepository;
        this.handlerFactory = handlerFactory;
        this.productRepository = productRepository;
    }

    public List<InventoryBatchDto> getBatchesForProduct(Long productId) {
        List<InventoryBatch> batches = batchRepository.findByProductIdOrderByExpiryDateAsc(productId);
        return batches.stream().map(b -> InventoryBatchDto.builder()
                        .id(b.getId())
                        .batchNumber(b.getBatchNumber())
                        .quantity(b.getQuantity())
                        .expiryDate(b.getExpiryDate())
                        .build())
                .collect(Collectors.toList());
    }

    public void updateInventory(UpdateInventoryRequest request){
        validateProductExists(request.getProductId());
        handlerFactory.getHandlerForProduct(request.getProductId())
                .handleUpdate(request);
    }

    private void validateProductExists(Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isEmpty()) {
            throw new IllegalArgumentException("Product with ID " + productId + " does not exist.");
        }
    }
}
