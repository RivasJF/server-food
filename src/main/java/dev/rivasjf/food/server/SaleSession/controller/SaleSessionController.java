package dev.rivasjf.food.server.SaleSession.controller;

import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionCreateDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionUpdateDto;
import dev.rivasjf.food.server.SaleSession.service.ISaleSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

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

    @Operation(summary = "Get all products of a sale session", description = "Retrieves a list of all products associated with a sale session")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Product.class)))
    @ApiResponse(responseCode = "404", description = "Sale session not found")
    @GetMapping("/{saleSessionId}")
    public ResponseEntity<ApiResponseDto<List<Product>>> getAllProductsOfSaleSession(@PathVariable Long saleSessionId) {
        List<Product> products = saleSessionService.getAllProductsOfSaleSession(saleSessionId);

        return ResponseEntity.ok(ApiResponseDto.<List<Product>>builder()
                .success(true)
                .data(products)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Update sale session products", description = "Updates the products associated with a sale session")
    @ApiResponse(responseCode = "200", description = "Sale session",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = SaleSessionResponseDto.class)))
    @ApiResponse(responseCode = "404", description = "Sale session not found")
    @ApiResponse(responseCode = "409", description = "Cannot update a closed session")
    @ApiResponse(responseCode = "409", description = "One or more products do not exist")
    @PutMapping("/{saleSessionId}")
    public ResponseEntity<ApiResponseDto<SaleSessionResponseDto>> updateProductsOfSaleSession(@PathVariable Long saleSessionId,@Valid @RequestBody SaleSessionUpdateDto saleSessionUpdateDto) {
        SaleSessionResponseDto saleSession = saleSessionService.updateSaleSessionProducts(saleSessionId, saleSessionUpdateDto);

        return ResponseEntity.ok(ApiResponseDto.<SaleSessionResponseDto>builder()
                .success(true)
                .data(saleSession)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Close a sale session", description = "Closes a sale session by its ID")
    @ApiResponse(responseCode = "200", description = "Sale session closed successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = SaleSessionResponseDto.class)))
    @ApiResponse(responseCode = "404", description = "Sale session not found")
    @ApiResponse(responseCode = "409", description = "Cannot close a closed session")
    @PatchMapping("/{saleSessionId}")
    public ResponseEntity<ApiResponseDto<SaleSessionResponseDto>> closeSaleSession(@PathVariable Long saleSessionId) {
        SaleSessionResponseDto saleSession = saleSessionService.closeSaleSession(saleSessionId);

        return ResponseEntity.ok(ApiResponseDto.<SaleSessionResponseDto>builder()
                .success(true)
                .data(saleSession)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Get active sale session", description = "Retrieves the active sale session")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved active sale session")
    @ApiResponse(responseCode = "404", description = "No se encontro ninguna session activa")
    @GetMapping("/active")
    public ResponseEntity<ApiResponseDto<SaleSessionResponseDto>> getSaleSessionActive() {
        SaleSessionResponseDto saleSession = saleSessionService.getSaleSessionActive();

        return ResponseEntity.ok(ApiResponseDto.<SaleSessionResponseDto>builder()
                .success(true)
                .data(saleSession)
                .timestamp(LocalDateTime.now())
                .build());
    }

}
