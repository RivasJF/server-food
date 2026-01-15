package dev.rivasjf.food.server.SaleSession.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Schema(description = "DTO representing a sale session response")
public record SaleSessionResponseDto (

        @Schema(description = "Unique identifier of the sale session", example = "1")
        Long id,

        @Schema(description = "Date of the sale session", example = "2023-10-27")
        LocalDate date,

        @Schema(description = "Time when the sale session was opened", example = "2023-10-27T10:00:00")
        LocalDateTime openedAt,

        @Schema(description = "Time when the sale session was closed", example = "2023-10-28T10:00:00")
        LocalDateTime closedAt,

        @Schema(description = "Status of the sale session", example = "true")
        boolean active
){}
