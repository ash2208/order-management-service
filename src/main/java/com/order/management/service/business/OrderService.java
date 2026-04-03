package com.order.management.service.business;

import com.order.management.service.controller.restmodels.request.CreateOrderRequest;
import com.order.management.service.controller.restmodels.request.UpdateOrderRequest;
import com.order.management.service.controller.restmodels.response.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrder(String orderId);

    OrderResponse updateOrder(String orderId, UpdateOrderRequest request);

    void deleteOrder(String orderId);
}
