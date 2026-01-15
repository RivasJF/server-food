package dev.rivasjf.food.server.SaleSession.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.List;

@Builder
@Schema(description = "DTO for creating a new sale session")
public record SaleSessionCreateDto (
        @Schema(
                description = "List of product identifiers included in the session",
                example = "[1, 2, 3]",
                minLength = 1,
                maxLength = 100
        )
        @NotEmpty(message = "The product list cannot be empty")
        @Size(max = 100, message = "Cannot exceed 100 products per session")
        List<Long> productIds
){}
