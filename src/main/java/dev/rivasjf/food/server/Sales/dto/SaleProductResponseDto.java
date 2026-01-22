package dev.rivasjf.food.server.Sales.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
@Schema(description = "DTO representing a list of products in a sale response")
public record SaleProductResponseDto(

        @Schema(description = "Unique identifier of the product", example = "1")
        Long id,

        @Schema(description = "Name of the product", example = "Hamburger")
        String name,

        @Schema(description = "Price of the product", example = "12.50")
        BigDecimal price,

        @Schema(description = "Quantity of the product", example = "2")
        Integer quantity,

        @Schema(description = "Subtotal of the product", example = "25.00")
        BigDecimal subtotal
) {
}
