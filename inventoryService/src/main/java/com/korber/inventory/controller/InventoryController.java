package com.korber.inventory.controller;

import com.korber.inventory.dto.InventoryBatchDto;
import com.korber.inventory.dto.UpdateInventoryRequest;
import com.korber.inventory.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<List<InventoryBatchDto>> getInventory(@PathVariable Long productId) {
        try {
            List<InventoryBatchDto> batches = inventoryService.getBatchesForProduct(productId);
            return ResponseEntity.ok(batches);
        } catch (IllegalArgumentException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping("/update")
    public ResponseEntity<String> updateInventory(@RequestBody UpdateInventoryRequest request) {
        try{
            inventoryService.updateInventory(request);
            return ResponseEntity.ok("Inventory Updated Successfully");
        }
        catch (IllegalArgumentException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: "+exception.getMessage());
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating inventory: " + exception.getMessage());
        }
    }
}
