package dev.rivasjf.food.server.Product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Schema(description = "DTO representing a product response")
public record ProductResponseDto(
    @Schema(description = "Unique identifier of the product", example = "1")
    Long id,

    @Schema(description = "Name of the product", example = "Hamburger")
    String name,

    @Schema(description = "Price of the product", example = "12.50")
    BigDecimal price,

    @Schema(description = "Status of the product", example = "true")
    boolean active,

    @Schema(description = "Creation date of the product", example = "2023-10-27")
    LocalDate createdAt
) {}