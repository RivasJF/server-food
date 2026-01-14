package dev.rivasjf.food.server.Product.controller;

import dev.rivasjf.food.server.Exeptions.dto.ApiResponseDto;
import dev.rivasjf.food.server.Product.dto.ProductCreateDto;
import dev.rivasjf.food.server.Product.dto.ProductResponseDto;
import dev.rivasjf.food.server.Product.dto.ProductUpdateDto;
import dev.rivasjf.food.server.Product.service.IProductService;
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
@RequestMapping("/api/products")
@Tag(name = "Products", description = "API for managing products")
public class ProductController {

    final private IProductService ProductService;
    public ProductController(IProductService iProductService) { this.ProductService = iProductService; }

    @Operation(summary = "Get all products", description = "Retrieves a list of all available products")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list",
            content = @Content(mediaType = "application/json", 
            array = @ArraySchema(schema = @Schema(implementation = ProductResponseDto.class))))
    @GetMapping()
    public ResponseEntity<ApiResponseDto<List<ProductResponseDto>>> getAllProductsActive() {
        List<ProductResponseDto> products = ProductService.getAllProductsActive();
        return ResponseEntity.ok(ApiResponseDto.<List<ProductResponseDto>>builder()
                .success(true)
                .data(products)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Create a new product", description = "Creates a new product with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping()
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> createProduct(@Valid @RequestBody ProductCreateDto productCreateDto) {
        ProductResponseDto createdProduct = ProductService.createProduct(productCreateDto);
        return ResponseEntity.ok(ApiResponseDto.<ProductResponseDto>builder()
                .success(true)
                .data(createdProduct)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Update a product", description = "Updates an existing product by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PatchMapping("/{productId}")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> updateProduct(@PathVariable Long productId,@Valid @RequestBody ProductUpdateDto productUpdateDto) {
        ProductResponseDto updatedProduct = ProductService.updateProduct(productId, productUpdateDto);
        return ResponseEntity.ok(ApiResponseDto.<ProductResponseDto>builder()
                .success(true)
                .data(updatedProduct)
                .timestamp(LocalDateTime.now())
                .build());
    }

    @Operation(summary = "Delete a product", description = "Deletes a product by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponseDto<String>> deleteProduct(@PathVariable Long productId) {
        String Message = ProductService.deleteProduct(productId);
        return ResponseEntity.ok(ApiResponseDto.<String>builder()
                .success(true)
                .data(Message)
                .timestamp(LocalDateTime.now())
                .build());
    }
}