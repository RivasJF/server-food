package dev.rivasjf.food.server.Debts.dto;

import dev.rivasjf.food.server.Sales.dto.SaleProductCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
@Schema(description = "DTO for creating a new sale")
public record DebtCreateDto (

        @NotEmpty(message = ERROR_MESSAGE_LIST_EMPTY)
        @Schema(description = "List of products in the sale")
        List<@Valid SaleProductCreateDto> products,

        @NotNull(message = ERROR_MESSAGE_PRICE_NULL)
        @DecimalMin(value = "0.0", inclusive = true, message = ERROR_MESSAGE_PRICE)
        @Digits(integer = 6,fraction = 2,message = ERROR_MESSAGE_PRICE_FORMAT)
        @Schema(description = "Discount applied to the sale", example = "10.00", minimum = "0.0")
        BigDecimal discount,

        @NotNull(message = ERROR_MESSAGE_PRICE_NULL)
        @DecimalMin(value = "0.0", inclusive = true, message = ERROR_MESSAGE_PRICE)
        @Digits(integer = 6,fraction = 2,message = ERROR_MESSAGE_PRICE_FORMAT)
        @Schema(description = "Amount paid by the debtor", example = "10.00", minimum = "0.0")
        BigDecimal amountPaid,

        @NotNull(message = ERROR_MESSAGE_PRICE_NULL)
        @Size(max = 100, message = ERROR_MESSAGE_NAME_LENGTH)
        @Schema(description = "Name of the debtor", example = "John Doe")
        String nameDebtor
){
    private static final String ERROR_MESSAGE_LIST_EMPTY =
            "Lista de productos no puede estar vacía";

    private static final String ERROR_MESSAGE_PRICE =
            "Descuento debe ser mayor o igual a 0.0";

    private static final String ERROR_MESSAGE_PRICE_FORMAT =
            "Descuento debe tener 8 digitos,(6 enteros, 2 decimales)";

    private static final String ERROR_MESSAGE_PRICE_NULL =
            "Descuento es requerido";

    private static final String ERROR_MESSAGE_NAME_LENGTH =
            "Nombre debe tener como máximo 100 caracteres";
}
