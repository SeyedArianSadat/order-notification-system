package com.arian.orderservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema
public class OrderResponse {
    @Schema(
            description = "Unique Order Identifier",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;
    @Schema(
            description = "Customer Name",
            example = "Arian"
    )
    private String customerName;
    @Schema(
            description = "product name",
            example = "LapTop"
    )
    private String productName;
    @Schema(
            description = "price",
            example = "2500"
    )
    private BigDecimal price;
    @Schema(
            description = "quantity",
            example = "2"
    )
    private Integer quantity;

    private LocalDateTime createdAt;
}
