package dev.rivasjf.food.server.Product.service;

import dev.rivasjf.food.server.Product.dto.ProductResponseDto;
import dev.rivasjf.food.server.Product.dto.ProductCreateDto;
import dev.rivasjf.food.server.Product.dto.ProductUpdateDto;

import java.util.List;

public interface IProductService {

    List<ProductResponseDto> getAllProductsActive();
    ProductResponseDto createProduct(ProductCreateDto productCreateDto);
    ProductResponseDto updateProduct(Long productId, ProductUpdateDto productUpdateDto);
    String deleteProduct(Long productId);

}
