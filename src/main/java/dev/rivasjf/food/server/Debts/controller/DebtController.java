package dev.rivasjf.food.server.Debts.controller;

import dev.rivasjf.food.server.Debts.dto.DebtCreateDto;
import dev.rivasjf.food.server.Debts.dto.DebtDataResponseDto;
import dev.rivasjf.food.server.Debts.service.IDebtService;
import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/debts")
@Tag(name = "Debts", description = "API for managing debts")
public class DebtController {

    final private IDebtService debtService;
    public DebtController(IDebtService debtService) { this.debtService = debtService; }

    @Operation(summary = "Create a new debt", description = "Creates a new debt with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debt created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DebtDataResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping()
    public ResponseEntity<ApiResponseDto<DebtDataResponseDto>> createDebt(@Valid @RequestBody DebtCreateDto debtCreateDto) {
        DebtDataResponseDto createdDebt = debtService.createDebt(debtCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<DebtDataResponseDto>builder()
                        .success(true)
                        .data(createdDebt)
                        .timestamp(LocalDateTime.now())
                .build());
    }
}
