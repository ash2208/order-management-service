package com.order.management.service.controller.restmodels.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {
    private String orderId;
    private String itemId;
    private int quantity;
}
