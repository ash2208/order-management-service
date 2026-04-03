package com.order.management.service.repository.impl;

import com.order.management.service.repository.OrderRepository;
import com.order.management.service.repository.entitymodels.OrderEntity;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final Map<String, OrderEntity> orders = new HashMap<>();

    @Override
    public OrderEntity findById(String orderId) {
        return orders.get(orderId);
    }

    @Override
    public void save(OrderEntity order) {
        orders.put(order.getOrderId(), order);
    }

    @Override
    public void delete(String orderId) {
        orders.remove(orderId);
    }
}