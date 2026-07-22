package com.arian.orderservice.service.interfaces;

import com.arian.orderservice.dto.CreateOrderRequest;
import com.arian.orderservice.dto.OrderResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest request);

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    void deleteOrder(Long id);
}
