package com.arian.orderservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request used to create a new customer order")
public class CreateOrderRequest {

    @NotBlank
    @Schema(
            description = "Customer Name",
            example = "Arian"
    )
    private String customerName;

    @NotBlank
    @Schema(
            description = "product name",
            example = "LapTop"
    )
    private String productName;

    @NotNull
    @Positive
    @Schema(
            description = "price",
            example = "2500"
    )
    private BigDecimal price;

    @NotNull
    @Positive
    @Schema(
            description = "quantity",
            example = "2"
    )
    private Integer quantity;
}
