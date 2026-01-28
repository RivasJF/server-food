package dev.rivasjf.food.server.Debts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.List;

@Builder
@Schema(description = "DTO representing a debtor with their debts")
public record DebtorWithDebtsResponseDto(
        @Schema(description = "Unique identifier of the debtor", example = "1")
        Long id,
        @Schema(description = "Name of the debtor", example = "John Doe")
        String name,
        @Schema(description = "Status of debtor", example = "true")
        Boolean active,
        @Schema(description = "List of debts associated with the debtor")
        List<DebtResponseDto> debts
) {
}
