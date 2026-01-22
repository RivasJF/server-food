package dev.rivasjf.food.server.Sales.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
@Schema(description = "DTO for creating a new sale")
public record SaleProductCreateDto(

        @NotNull(message = ERROR_MESSAGE_ID_NULL)
        @Schema(description = "Unique identifier of the product", example = "1")
        Long id,

        @NotNull(message = ERROR_MESSAGE_QUANTITY_NULL)
        @Min(value = 1, message = ERROR_MESSAGE_QUANTITY_MIN)
        @Schema(description = "Quantity of the product", example = "2")
        Integer quantity
){
    private static final String ERROR_MESSAGE_ID_NULL =
            "Id del producto es requerido";
    private static final String ERROR_MESSAGE_QUANTITY_NULL =
            "Cantidad es requerida";
    private static final String ERROR_MESSAGE_QUANTITY_MIN =
            "Cantidad mínima debe ser 1";
}
