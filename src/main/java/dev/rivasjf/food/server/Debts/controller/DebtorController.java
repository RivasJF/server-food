package dev.rivasjf.food.server.Debts.controller;

import dev.rivasjf.food.server.Debts.dto.DebtorResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorWithDebtsResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtsPayCreateDto;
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

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/debtors")
@Tag(name = "Debtors", description = "API for managing debtors")
public class DebtorController {

    final private IDebtService debtService;
    public DebtorController(IDebtService debtService) { this.debtService = debtService; }

    @Operation(summary = "Get all debtors", description = "Retrieves a list of all debtors")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debtors retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = DebtorResponseDto.class))))
    })
    @GetMapping
    public ResponseEntity<ApiResponseDto<List<DebtorResponseDto>>> getAllDebtors() {
        List<DebtorResponseDto> debtors = debtService.getAllDebtors();
        return ResponseEntity.ok(ApiResponseDto.<List<DebtorResponseDto>>builder()
                .success(true)
                .data(debtors)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Get debtor with debts", description = "Retrieves a debtor with their debts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debtor with debts retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DebtorWithDebtsResponseDto.class)))
    })
    @GetMapping("/{debtorId}")
    public ResponseEntity<ApiResponseDto<DebtorWithDebtsResponseDto>> getDebtorWithDebts(@PathVariable("debtorId") Long debtorId) {
        DebtorWithDebtsResponseDto debtor = debtService.getDebtorWithDebts(debtorId);
        return ResponseEntity.ok(ApiResponseDto.<DebtorWithDebtsResponseDto>builder()
                .success(true)
                .data(debtor)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Paid debts", description = "Paid debts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Debtor with debts ",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DebtorWithDebtsResponseDto.class)))
    })
    @PostMapping ("/paid")
    public  ResponseEntity<ApiResponseDto<DebtorWithDebtsResponseDto>> paidDebts(@Valid @RequestBody DebtsPayCreateDto debtsPayCreateDto) {
        DebtorWithDebtsResponseDto debtor = debtService.paidDebts(debtsPayCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<DebtorWithDebtsResponseDto>builder()
                        .success(true)
                        .data(debtor)
                        .timestamp(LocalDateTime.now())
                .build());
    }
}
