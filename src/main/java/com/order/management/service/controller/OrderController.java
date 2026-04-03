package com.order.management.service.controller;

import com.order.management.service.business.OrderService;
import com.order.management.service.controller.restmodels.request.CreateOrderRequest;
import com.order.management.service.controller.restmodels.request.UpdateOrderRequest;
import com.order.management.service.controller.restmodels.response.OrderResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create Order
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody CreateOrderRequest request) {

        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.ok(response);
    }

    // Get Order
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(
            @PathVariable String orderId) {

        OrderResponse response = orderService.getOrder(orderId);
        return ResponseEntity.ok(response);
    }

    // Update Order
    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable String orderId,
            @RequestBody UpdateOrderRequest request) {

        OrderResponse response = orderService.updateOrder(orderId, request);
        return ResponseEntity.ok(response);
    }

    // Delete Order
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable String orderId) {

        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}
