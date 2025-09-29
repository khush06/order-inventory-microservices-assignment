package com.korber.inventory.factory;

import com.korber.inventory.entity.Product;
import com.korber.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class InventoryHandlerFactory {
    private final ApplicationContext applicationContext;
    private final ProductRepository productRepository;

    @Autowired
    public InventoryHandlerFactory(ApplicationContext applicationContext, ProductRepository productRepository) {
        this.applicationContext = applicationContext;
        this.productRepository = productRepository;
    }

    public InventoryHandler getHandlerForProduct(Long productId) {
        Product product = productRepository.findById(productId).orElse(null);
        String type = product != null && product.getType() != null ? product.getType() : "HOME_APPLIANCES";
        Map<String, InventoryHandler> handlers = applicationContext.getBeansOfType(InventoryHandler.class);
        return handlers.getOrDefault(type, handlers.get("HOME_APPLIANCES"));
    }
}