package dev.rivasjf.food.server.Product.dto;

import dev.rivasjf.food.server.Product.entity.Product;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
public class ProductUpdateDto {

    @Size(max = 100, message = "Name must be under 100 characters")
    private String name;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 6, fraction = 2)
    private BigDecimal price;

    public void applyPatch(Product product) {
        if (name != null) product.setName(name);
        if (price != null) product.setPrice(price);
    }
}