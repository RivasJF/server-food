package dev.rivasjf.food.server.Product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Schema(description = "DTO for creating a new product")
public class ProductCreateDto {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be under 100 characters")
    @Schema(description = "Name of the product", example = "Hamburger", maxLength = 100)
    private String name;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 6,fraction = 2,message = "Price format must be up to 8 digits total (6 integers, 2 decimals)")
    @Schema(description = "Price of the product", example = "12.50", minimum = "0.01")
    private BigDecimal price;
}