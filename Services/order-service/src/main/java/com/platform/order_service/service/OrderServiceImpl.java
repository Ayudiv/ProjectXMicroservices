package com.platform.order_service.service;

import com.platform.order_service.DTO.OrderRequestDTO;
import com.platform.order_service.entity.OrderEntity;
import com.platform.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;


    @Override
    @Transactional
    public OrderEntity createOrder(OrderRequestDTO orderRequestDTO) {

        log.info("Creating order for product {}",orderRequestDTO.getProductName());
        OrderEntity orderEntity = OrderEntity.builder()
                .productName(orderRequestDTO.getProductName())
                .quantity(orderRequestDTO.getQuantity())
                .price(orderRequestDTO.getPrice())
                .status("CREATED").build();

        return orderRepository.save(orderEntity);
    }
}
