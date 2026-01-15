package dev.rivasjf.food.server.SaleSession.controller;

import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionCreateDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;
import dev.rivasjf.food.server.SaleSession.service.ISaleSessionService;
import dev.rivasjf.food.server.SaleSession.service.SaleSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Tag(name = "Sale Sessions", description = "API for managing sale sessions")
@RestController
@RequestMapping("/api/sale-sessions")
public class SaleSessionController {
    final private ISaleSessionService saleSessionService;

    public SaleSessionController(ISaleSessionService isaleSessionService) {
        this.saleSessionService = isaleSessionService;
    }

    @Operation(summary = "Create a new sale session", description = "Creates a new sale session with the provided details")
    @ApiResponse(responseCode = "200", description = "Sale session created successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = SaleSessionResponseDto.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    @PostMapping()
    public ResponseEntity<ApiResponseDto<SaleSessionResponseDto>> createSaleSessionService(@Valid @RequestBody SaleSessionCreateDto saleSessionCreateDto) {
        SaleSessionResponseDto saleSession = saleSessionService.createSaleSession(saleSessionCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<SaleSessionResponseDto>builder()
                .success(true)
                .data(saleSession)
                .timestamp(LocalDateTime.now())
                .build());
    }

}
