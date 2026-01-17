package dev.rivasjf.food.server.Product.dto;

import dev.rivasjf.food.server.Product.entity.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Builder;
import java.math.BigDecimal;

@Builder
@Schema(description = "DTO for updating an existing product")
public record ProductUpdateDto(

    @Size(max = 100, message = ERROR_MESSAGE_NAME_LENGTH)
    @Schema(description = DESCRIPTION_NAME, example = "Cheeseburger", maxLength = 100)
    String name,


    @DecimalMin(value = "0.0", inclusive = false, message = ERROR_MESSAGE_PRICE)
    @Digits(integer = 6, fraction = 2, message = ERROR_MESSAGE_PRICE_FORMAT)
    @Schema(description = DESCRIPTION_PRICE, example = "15.00", minimum = "0.01")
    BigDecimal price
) {
    public void applyPatch(Product product) {
        if (name != null) product.setName(name);
        if (price != null) product.setPrice(price);
    }

    private static final String ERROR_MESSAGE_NAME_LENGTH =
            "Nombre debe tener como máximo 100 caracteres";

    private static final String ERROR_MESSAGE_PRICE =
            "Precio debe ser mayor que 0.0";

    private static final String ERROR_MESSAGE_PRICE_FORMAT =
            "Precio debe tener 8 digitos,(6 enteros, 2 decimales)";

    private static final String DESCRIPTION_NAME =
            "New name of the product";

    private static final String DESCRIPTION_PRICE =
            "New price of the product";

}