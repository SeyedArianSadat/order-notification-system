package com.arian.orderservice.mapper;

import com.arian.orderservice.dto.CreateOrderRequest;
import com.arian.orderservice.dto.OrderResponse;
import com.arian.orderservice.model.CustomerOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerOrderMapper {
    CustomerOrder toEntity(CreateOrderRequest request);

    @Mapping(source = "orderId", target = "id")
    OrderResponse toResponse(CustomerOrder order);
}
