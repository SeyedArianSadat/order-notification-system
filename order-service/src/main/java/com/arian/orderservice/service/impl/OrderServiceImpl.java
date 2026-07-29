package com.arian.orderservice.service.impl;

import com.arian.orderservice.dto.CreateOrderRequest;
import com.arian.orderservice.dto.OrderResponse;
import com.arian.orderservice.dto.UpdateOrderRequest;
import com.arian.orderservice.event.OrderCreatedEvent;
import com.arian.orderservice.event.OrderUpdatedEvent;
import com.arian.orderservice.exception.ResourceNotFoundException;
import com.arian.orderservice.mapper.CustomerOrderMapper;
import com.arian.orderservice.model.CustomerOrder;
import com.arian.orderservice.producer.OrderProducer;
import com.arian.orderservice.repository.CustomerOrderRepository;
import com.arian.orderservice.service.interfaces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final CustomerOrderRepository repository;
    private final OrderProducer orderProducer;
    private final CustomerOrderMapper mapper;

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        log.info("Creating order for customer: {}", request.getCustomerName());

        CustomerOrder order = mapper.toEntity(request);

        CustomerOrder savedOrder = repository.save(order);

        log.info("Order {} saved successfully.", savedOrder.getOrderId());

        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(savedOrder.getOrderId())
                .customerName(savedOrder.getCustomerName())
                .productName(savedOrder.getProductName())
                .quantity(savedOrder.getQuantity())
                .price(savedOrder.getPrice())
                .build();

        orderProducer.sendOrderCreatedEvent(event);

        log.info("Kafka event sent for order {}", savedOrder.getOrderId());

        return mapper.toResponse(savedOrder);
    }

    @Override
    public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {

        log.info("Updating order with id {}", id);

        CustomerOrder order = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id: " + id));

        order.setCustomerName(request.getCustomerName());
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());

        CustomerOrder updatedOrder = repository.save(order);

        OrderUpdatedEvent event = OrderUpdatedEvent.builder()
                .orderId(updatedOrder.getOrderId())
                .customerName(updatedOrder.getCustomerName())
                .productName(updatedOrder.getProductName())
                .quantity(updatedOrder.getQuantity())
                .price(updatedOrder.getPrice())
                .build();

        orderProducer.sendOrderUpdatedEvent(event);

        log.info("Kafka update event sent for order {}", updatedOrder.getOrderId());

        return mapper.toResponse(updatedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponse> getOrders(
            String customerName,
            Pageable pageable) {

        log.info("Fetching orders. customerName={}, page={}, size={}",
                customerName,
                pageable.getPageNumber(),
                pageable.getPageSize());

        if (customerName != null && !customerName.isBlank()) {

            return repository
                    .findByCustomerNameContainingIgnoreCase(customerName, pageable)
                    .map(mapper::toResponse);
        }

        return repository
                .findAll(pageable)
                .map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public OrderResponse getOrderById(Long id) {

        log.info("Fetching order with id {}", id);

        CustomerOrder order = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id: " + id));

        return mapper.toResponse(order);
    }

    @Override
    public void deleteOrder(Long id) {

        log.info("Deleting order {}", id);

        CustomerOrder order = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id: " + id));

        repository.delete(order);

        log.info("Order {} deleted successfully.", id);
    }
}

