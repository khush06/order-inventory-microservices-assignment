package com.korber.inventory.factory;
import com.korber.inventory.dto.UpdateInventoryRequest;
import com.korber.inventory.entity.InventoryBatch;
import com.korber.inventory.repository.InventoryBatchRepository;
import com.korber.inventory.repository.ProductRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;

@Component("HOME_APPLIANCES")
public class HomeAppliancesInventoryHandler implements InventoryHandler{

    private final InventoryBatchRepository batchRepository;
    private final ProductRepository productRepository;

    public HomeAppliancesInventoryHandler(InventoryBatchRepository batchRepository, ProductRepository productRepository) {
        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public void handleUpdate(UpdateInventoryRequest request) {
        Long productId = request.getProductId();
        Map<String, Integer> batchesToDeduct = request.getBatchesToDeduct();

        if (batchesToDeduct != null && !batchesToDeduct.isEmpty()) {
            for (Map.Entry<String, Integer> e : batchesToDeduct.entrySet()) {
                String batchNum = e.getKey();
                int deduct = e.getValue();
                Optional<InventoryBatch> batchOpt = batchRepository.findAll()
                        .stream()
                        .filter(b -> b.getBatchNumber().equals(batchNum) && b.getProduct().getId().equals(productId))
                        .findFirst();
                if (batchOpt.isPresent()) {
                    InventoryBatch batch = batchOpt.get();
                    if(batch.getQuantity() >= deduct) {
                        int newQty = batch.getQuantity() - deduct;
                        batch.setQuantity(newQty);
                        batchRepository.save(batch);
                    }
                    else {
                        throw new IllegalArgumentException("Invalid Quantity");
                    }
                }
            }
        }
    }
}
