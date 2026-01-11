package dev.rivasjf.food.server.Product.dto;

import dev.rivasjf.food.server.Product.entity.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Schema(description = "DTO for updating an existing product")
public class ProductUpdateDto {

    @Size(max = 100, message = "Name must be under 100 characters")
    @Schema(description = "New name of the product", example = "Cheeseburger", maxLength = 100)
    private String name;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 6, fraction = 2)
    @Schema(description = "New price of the product", example = "15.00", minimum = "0.01")
    private BigDecimal price;

    public void applyPatch(Product product) {
        if (name != null) product.setName(name);
        if (price != null) product.setPrice(price);
    }
}