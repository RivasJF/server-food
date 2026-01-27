package dev.rivasjf.food.server.Debts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "DTO representing a list of products in a sale response")
public record DebtorResponseDto(
        @Schema(description = "Unique identifier of the product", example = "1")
        Long id,
        @Schema(description = "Name of the product", example = "Hamburger")
        String name,
        @Schema(description = "Status of debtor", example = "true")
        Boolean active
) {
}
