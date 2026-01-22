package dev.rivasjf.food.server.Sales.controller;

import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import dev.rivasjf.food.server.Sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.Sales.service.ISaleService;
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
@RequestMapping("/api/sales")
@Tag(name = "Sales", description = "API for managing sales")
public class SaleController {

    final private ISaleService SaleService;
    public SaleController(ISaleService iSaleService) { this.SaleService = iSaleService; }

    @Operation(summary = "Create a new sale", description = "Creates a new sale with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sale created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = SaleResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping()
    public ResponseEntity<ApiResponseDto<SaleResponseDto>> createSale(@Valid @RequestBody SaleCreateDto saleCreateDto) {
        SaleResponseDto createdSale = SaleService.createSale(saleCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<SaleResponseDto>builder()
                .success(true)
                .data(createdSale)
                .timestamp(LocalDateTime.now())
                .build());
    }

}
