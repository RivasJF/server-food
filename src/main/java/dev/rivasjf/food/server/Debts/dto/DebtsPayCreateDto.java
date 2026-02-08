package dev.rivasjf.food.server.Debts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
@Schema(description = "DTO for creating a new sale")
public record DebtsPayCreateDto(

        @NotNull(message = ERROR_MESSAGE_EMPTY)
        @Schema(description = "Unique identifier of the debtor", example = "1")
        Long debtorId,

        @NotNull(message = ERROR_MESSAGE_PRICE_NULL)
        @DecimalMin(value = "0.0", inclusive = true, message = ERROR_MESSAGE_PRICE)
        @Digits(integer = 6,fraction = 2,message = ERROR_MESSAGE_PRICE_FORMAT)
        @Schema(description = "Amount paid by the debtor", example = "10.00", minimum = "0.0")
        BigDecimal amount
) {
    private static final String ERROR_MESSAGE_EMPTY =
            "Lista de productos no puede estar vacía";

    private static final String ERROR_MESSAGE_PRICE =
            "Descuento debe ser mayor o igual a 0.0";

    private static final String ERROR_MESSAGE_PRICE_FORMAT =
            "Descuento debe tener 8 digitos,(6 enteros, 2 decimales)";

    private static final String ERROR_MESSAGE_PRICE_NULL =
            "Descuento es requerido";

}
