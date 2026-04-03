package com.order.management.service.business.mapper;

import com.order.management.service.controller.restmodels.request.CreateOrderRequest;
import com.order.management.service.controller.restmodels.request.UpdateOrderRequest;
import com.order.management.service.controller.restmodels.response.OrderResponse;
import com.order.management.service.repository.entitymodels.OrderEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    // DTO → Entity (Create)
    public OrderEntity toEntity(CreateOrderRequest request) {
        if (request == null) return null;

        return new OrderEntity(
                request.getOrderId(),
                request.getItemId(),
                request.getQuantity(),
                null // status will be set in service
        );
    }

    // Update DTO → Existing Entity
    public void updateEntity(UpdateOrderRequest request, OrderEntity entity) {
        if (request == null || entity == null) return;

        entity.setQuantity(request.getQuantity());
    }

    // Entity → Response DTO
    public OrderResponse toResponse(OrderEntity entity) {
        if (entity == null) return null;

        String status = entity.getStatus() != null ? entity.getStatus().name() : null;

        return new OrderResponse(
                entity.getOrderId(),
                entity.getItemId(),
                entity.getQuantity(),
                status
        );
    }
}