package dev.rivasjf.food.server.Debts.dto;

import dev.rivasjf.food.server.Debts.entity.DebtsStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Schema(description = "DTO representing a list of products in a sale response")
public record DebtResponseDto (

        @Schema(description = "Unique identifier of the product", example = "1")
        Long id,

        @Schema(description = "Amount of the debt", example = "100.00")
        BigDecimal amount,

        @Schema(description = "Date of the debt", example = "2023-10-27")
        LocalDate date,

        @Schema(description = "Status of the debt", example = "PENDING")
        DebtsStatus status
) {
}
