package dev.rivasjf.food.server.Debts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record DebtorAmountResponseDto(

        @Schema(description = "Unique identifier of the product", example = "1")
        Long id,

        @Schema(description = "Name of debtor", example = "Alex")
        String name,

        @Schema(description = "Status of debtor", example = "true")
        Boolean active,

        @Schema(description = "Amount total of debtor", example = "100.00")
        BigDecimal amount
) {
}
