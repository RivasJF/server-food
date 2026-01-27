package dev.rivasjf.food.server.Debts.dto;

import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Schema(description = "DTO representing a list of products in a sale response")
public record DebtDataResponseDto(

        @Schema(description = "Sale entity")
        SaleResponseDto sale,

        @Schema(description = "Debtor entity")
        DebtorResponseDto debtor,

        @Schema(description = "Debt entity")
        DebtResponseDto debt
){
}
