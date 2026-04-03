package com.order.management.service.repository.entitymodels;

import com.order.management.service.repository.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {
    private String orderId;
    private String itemId;
    private int quantity;
    private OrderStatus status;
}
