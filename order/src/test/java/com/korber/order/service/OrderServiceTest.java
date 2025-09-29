package com.korber.order.service;

import com.korber.order.dto.PlaceOrderRequest;
import com.korber.order.entity.Order;
import com.korber.order.repository.OrderRepository;
import com.korber.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private RestTemplate restTemplate;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testPlaceOrderSuccess() {
        PlaceOrderRequest request = PlaceOrderRequest.builder()
                .productId(101L)
                .batchesToDeduct(Map.of("BATCH-001", 10))
                .build();

        when(restTemplate.postForEntity(anyString(), any(), eq(String.class)))
                .thenReturn(null);

        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        String response = orderService.placeOrder(request);

        assertTrue(response.contains("Order placed successfully"));
        verify(orderRepository, times(1)).save(any(Order.class));
        verify(restTemplate, times(1)).postForEntity(anyString(), eq(request), eq(String.class));
    }

    @Test
    void testPlaceOrderInventoryFails() {
        PlaceOrderRequest request = PlaceOrderRequest.builder()
                .productId(101L)
                .batchesToDeduct(Map.of("BATCH-001", 1000))
                .build();

        when(restTemplate.postForEntity(anyString(), any(), eq(String.class)))
                .thenThrow(new RuntimeException("Insufficient inventory"));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            orderService.placeOrder(request);
        });

        assertEquals("Failed to update inventory: Insufficient inventory", ex.getMessage());
        verify(orderRepository, never()).save(any(Order.class));
    }
}

