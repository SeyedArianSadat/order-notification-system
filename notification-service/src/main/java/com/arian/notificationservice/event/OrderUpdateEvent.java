package com.arian.notificationservice.event;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderUpdateEvent {

    private Long orderId;
    private String customerName;
    private String productName;
    private Integer quantity;
    private Double price;
}