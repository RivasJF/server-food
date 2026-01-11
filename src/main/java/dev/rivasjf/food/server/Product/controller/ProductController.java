package dev.rivasjf.food.server.Product.controller;

import dev.rivasjf.food.server.Product.dto.ProductCreateDto;
import dev.rivasjf.food.server.Product.dto.ProductResponseDto;
import dev.rivasjf.food.server.Product.dto.ProductUpdateDto;
import dev.rivasjf.food.server.Product.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    final private IProductService ProductService;
    public ProductController(IProductService iProductService) { this.ProductService = iProductService; }

    @GetMapping()
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        return ResponseEntity.ok(ProductService.getAllProducts());
    }

    @PostMapping()
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductCreateDto productCreateDto) {
        return ResponseEntity.ok(ProductService.createProduct(productCreateDto));
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long productId,@Valid @RequestBody ProductUpdateDto productUpdateDto) {
        return ResponseEntity.ok(ProductService.updateProduct(productId, productUpdateDto));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        ProductService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }
}