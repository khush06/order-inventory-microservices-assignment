package com.korber.order.service;

import com.korber.order.dto.PlaceOrderRequest;
import com.korber.order.entity.Order;
import com.korber.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;

    @Value("${inventory.service.url}")
    private String inventoryServiceUrl;

    public OrderService(OrderRepository orderRepository, RestTemplate restTemplate) {
        this.orderRepository = orderRepository;
        this.restTemplate = restTemplate;
    }

    public String placeOrder(PlaceOrderRequest request) {
        try {
            restTemplate.postForEntity(
                    inventoryServiceUrl + "/update",
                    request,
                    String.class
            );
        } catch (Exception ex) {
            throw new RuntimeException("Failed to update inventory: " + ex.getMessage());
        }

        Order order = Order.builder()
                .productId(request.getProductId())
                .quantity(request.getBatchesToDeduct().values().stream().mapToInt(Integer::intValue).sum())
                .orderTime(LocalDateTime.now())
                .build();

        orderRepository.save(order);

        return "Order placed successfully. Order ID: " + order.getId();
    }
}

