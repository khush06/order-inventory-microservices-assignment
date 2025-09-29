package com.korber.inventory.factory;

import com.korber.inventory.dto.UpdateInventoryRequest;

public interface InventoryHandler {
    public void handleUpdate(UpdateInventoryRequest request);
}
