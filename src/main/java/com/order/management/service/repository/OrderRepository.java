package com.order.management.service.repository;

import com.order.management.service.repository.entitymodels.OrderEntity;

public interface OrderRepository {

    OrderEntity findById(String orderId);

    void save(OrderEntity order);

    void delete(String orderId);
}