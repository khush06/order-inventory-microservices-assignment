package com.korber.inventory.repository;
import com.korber.inventory.entity.InventoryBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface InventoryBatchRepository extends JpaRepository<InventoryBatch, Long> {
    @Query("SELECT batch FROM InventoryBatch batch WHERE batch.product.id = :productId ORDER BY batch.expiryDate ASC")
    List<InventoryBatch> findByProductIdOrderByExpiryDateAsc(@Param("productId") Long productId);
}
