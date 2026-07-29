package com.arian.orderservice.controller;

import com.arian.orderservice.dto.CreateOrderRequest;
import com.arian.orderservice.dto.OrderResponse;
import com.arian.orderservice.dto.UpdateOrderRequest;
import com.arian.orderservice.service.interfaces.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(
        name = "Orders",
        description = "Order Management APIs"
)
public class OrderController {

    private final OrderService orderService;

    @Operation(
            summary = "Create Order",
            description = "Creates a new order and publishes an OrderCreatedEvent to Kafka."
    )
    @ApiResponse(responseCode = "201", description = "Order Created Successfully")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public OrderResponse createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(request);
    }

    @Operation(
            summary = "Update Order",
            description = "Updates an existing order."
    )
    @ApiResponse(responseCode = "200", description = "Order Updated Successfully")
    @ApiResponse(responseCode = "404", description = "Order Not Found")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public OrderResponse updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderRequest request) {

        return orderService.updateOrder(id, request);
    }

    @Operation(
            summary = "Get All Orders",
            description = "Returns all customer orders."
    )
    @ApiResponse(responseCode = "200", description = "Orders Retrieved Successfully")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Page<OrderResponse> getOrders(
            @RequestParam(required = false) String customerName,
            Pageable pageable
    ) {

        return orderService.getOrders(customerName, pageable);
    }

    @Operation(
            summary = "Get Order By Id",
            description = "Returns a specific order."
    )
    @ApiResponse(responseCode = "200", description = "Order Found")
    @ApiResponse(responseCode = "404", description = "Order Not Found")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public OrderResponse getOrderById(
            @PathVariable Long id) {

        return orderService.getOrderById(id);
    }

    @Operation(
            summary = "Delete Order",
            description = "Deletes an order by id."
    )
    @ApiResponse(responseCode = "204", description = "Order Deleted Successfully")
    @ApiResponse(responseCode = "404", description = "Order Not Found")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);
    }

}