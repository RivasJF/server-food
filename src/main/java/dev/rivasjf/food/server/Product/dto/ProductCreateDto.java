package dev.rivasjf.food.server.Product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
@Schema(description = "DTO for creating a new product")
public record ProductCreateDto(
    @NotBlank(message = ERROR_MESSAGE_NAME_BLANK)
    @Size(max = 100, message = ERROR_MESSAGE_NAME_LENGTH)
    @Schema(description = "Name of the product", example = "Hamburger", maxLength = 100)
    String name,

    @NotNull(message = ERROR_MESSAGE_PRICE_NULL)
    @DecimalMin(value = "0.0", inclusive = false, message = ERROR_MESSAGE_PRICE)
    @Digits(integer = 6,fraction = 2,message = ERROR_MESSAGE_PRICE_FORMAT)
    @Schema(description = "Price of the product", example = "12.50", minimum = "0.01")
    BigDecimal price
) {

    private static final String ERROR_MESSAGE_NAME_LENGTH =
            "Nombre debe tener como máximo 100 caracteres";

    private static final String ERROR_MESSAGE_NAME_BLANK =
            "Nombre es requerido";

    private static final String ERROR_MESSAGE_PRICE =
            "Precio debe ser mayor que 0.0";

    private static final String ERROR_MESSAGE_PRICE_NULL =
            "Precio es requerido";

    private static final String ERROR_MESSAGE_PRICE_FORMAT =
            "Precio debe tener 8 digitos,(6 enteros, 2 decimales)";


}