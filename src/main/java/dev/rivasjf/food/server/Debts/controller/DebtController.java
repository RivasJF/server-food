package dev.rivasjf.food.server.Debts.controller;

import dev.rivasjf.food.server.Debts.dto.*;
import dev.rivasjf.food.server.Debts.service.IDebtService;
import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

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
    @PostMapping
    public ResponseEntity<ApiResponseDto<DebtDataResponseDto>> createDebt(@Valid @RequestBody DebtCreateDto debtCreateDto) {
        DebtDataResponseDto createdDebt = debtService.createDebt(debtCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<DebtDataResponseDto>builder()
                .success(true)
                .data(createdDebt)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Get all amount of debts per debtor", description = "Retrieves a list of all debtors")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debtors retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = DebtTotalResponseDto.class))))

    })
    @GetMapping("/total")
    public ResponseEntity<ApiResponseDto<DebtTotalResponseDto>> getAllDebtorsTotal() {
        DebtTotalResponseDto debtors = debtService.getTotalDebts();
        return ResponseEntity.ok(ApiResponseDto.<DebtTotalResponseDto>builder()
                .success(true)
                .data(debtors)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Get all active debtors with pending or partial debts", description = "Retrieves a list of all active debtors with their pending or partial debts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debtors retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = DebtorWithDebtsResponseDto.class))))
    })
    @GetMapping("/active")
    public ResponseEntity<ApiResponseDto<List<DebtorWithDebtsResponseDto>>> getAllActiveDebtorsWithPendingOrPartialDebts() {
        List<DebtorWithDebtsResponseDto> debtors = debtService.getAllActiveDebtorsWithPendingOrPartialDebts();
        return ResponseEntity.ok(ApiResponseDto.<List<DebtorWithDebtsResponseDto>>builder()
                .success(true)
                .data(debtors)
                .timestamp(LocalDateTime.now())
                .build());
    }
}
