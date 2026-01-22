package dev.rivasjf.food.server.sales.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Schema(description = "DTO representing a sale response")
public record SaleResponseDto (

        @Schema(description = "Unique identifier of the sale", example = "1")
        Long id,

        @Schema(description = "List of products in the sale")
        List<SaleProductResponseDto> products,

        @Schema(description = "Discount applied to the sale", example = "10.00")
        BigDecimal discount,

        @Schema(description = "Total amount of the sale", example = "100.00")
        BigDecimal total,

        @Schema(description = "Date and time when the sale was created", example = "2023-10-27T10:30:00")
        LocalDateTime createdAt

){
}
