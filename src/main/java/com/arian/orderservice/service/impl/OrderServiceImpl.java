package com.arian.orderservice.service.impl;


import com.arian.orderservice.dto.CreateOrderRequest;
import com.arian.orderservice.dto.OrderResponse;
import com.arian.orderservice.mapper.CustomerOrderMapper;
import com.arian.orderservice.model.CustomerOrder;
import com.arian.orderservice.repository.CustomerOrderRepository;
import com.arian.orderservice.service.interfaces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CustomerOrderRepository repository;
    private final CustomerOrderMapper mapper;


    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
        CustomerOrder order = mapper.toEntity(request);

        CustomerOrder savedOrder = repository.save(order);

        return mapper.toResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
