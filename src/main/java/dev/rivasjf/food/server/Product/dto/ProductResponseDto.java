package dev.rivasjf.food.server.Product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Schema(description = "DTO representing a product response")
public class ProductResponseDto {
    @Schema(description = "Unique identifier of the product", example = "1")
    private Long id;

    @Schema(description = "Name of the product", example = "Hamburger")
    private String name;

    @Schema(description = "Price of the product", example = "12.50")
    private BigDecimal price;

    @Schema(description = "Status of the product", example = "true")
    private boolean active;

    @Schema(description = "Creation date of the product", example = "2023-10-27")
    private LocalDate createdAt;
}