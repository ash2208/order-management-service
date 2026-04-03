package com.order.management.service.business.impl;

import com.order.management.service.business.OrderService;
import com.order.management.service.client.InventoryClient;
import com.order.management.service.controller.restmodels.request.CreateOrderRequest;
import com.order.management.service.controller.restmodels.request.UpdateOrderRequest;
import com.order.management.service.controller.restmodels.response.OrderResponse;
import com.order.management.service.business.mapper.OrderMapper;
import com.order.management.service.repository.OrderRepository;
import com.order.management.service.repository.OrderStatus;
import com.order.management.service.repository.entitymodels.OrderEntity;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final InventoryClient inventoryClient;

    public OrderServiceImpl(OrderRepository orderRepository,
                            OrderMapper orderMapper,
                            InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.inventoryClient = inventoryClient;
    }

    // 🔥 MOST IMPORTANT METHOD (CM will analyze this)
    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        // Call IMS
        var itemResponse = inventoryClient.getInventory(request.getItemId());

        // 🔥 CRITICAL LOGIC (CM should detect this)
        if (itemResponse.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        // Create Order
        OrderEntity entity = orderMapper.toEntity(request);
        entity.setStatus(OrderStatus.CREATED);

        orderRepository.save(entity);

        return orderMapper.toResponse(entity);
    }

    @Override
    public OrderResponse getOrder(String orderId) {

        OrderEntity entity = orderRepository.findById(orderId);

        if (entity == null) {
            throw new RuntimeException("Order not found: " + orderId);
        }

        return orderMapper.toResponse(entity);
    }

    @Override
    public OrderResponse updateOrder(String orderId, UpdateOrderRequest request) {

        OrderEntity entity = orderRepository.findById(orderId);

        if (entity == null) {
            throw new RuntimeException("Order not found: " + orderId);
        }

        entity.setQuantity(request.getQuantity());

        orderRepository.save(entity);

        return orderMapper.toResponse(entity);
    }

    @Override
    public void deleteOrder(String orderId) {

        OrderEntity entity = orderRepository.findById(orderId);

        if (entity == null) {
            throw new RuntimeException("Order not found: " + orderId);
        }

        orderRepository.delete(orderId);
    }
}
