package com.platform.order_service.service;

import com.platform.order_service.DTO.OrderRequestDTO;
import com.platform.order_service.entity.OrderEntity;

public interface OrderService {
    OrderEntity createOrder(OrderRequestDTO orderRequestDTO);
}
