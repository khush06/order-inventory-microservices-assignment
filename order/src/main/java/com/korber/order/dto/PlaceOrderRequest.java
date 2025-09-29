package com.korber.order.dto;

import lombok.*;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaceOrderRequest {
    private Long productId;
    private Map<String, Integer> batchesToDeduct;
}
