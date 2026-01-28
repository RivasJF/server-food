package dev.rivasjf.food.server.Debts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
@Schema(description = "DTO representing a list of products in a sale response")
public record DebtTotalResponseDto (

        @Schema(description = "List of debtors")
        List<DebtorAmountResponseDto> debtors,

        @Schema(description = "Total amount of debts")
        BigDecimal total
) {}
