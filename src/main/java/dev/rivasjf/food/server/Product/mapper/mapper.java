package dev.rivasjf.food.server.Product.mapper;

import dev.rivasjf.food.server.Product.dto.ProductCreateDto;
import dev.rivasjf.food.server.Product.dto.ProductResponseDto;
import dev.rivasjf.food.server.Product.entity.Product;

public class mapper {

    public static ProductResponseDto toDto (Product product) {
        if (product == null) return null;
        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .active(product.isActive())
                .createdAt(product.getCreate_at())
                .build();
    }

    public static Product toEntity (ProductCreateDto productCreateDto) {
        if (productCreateDto == null) return null;
        return Product.builder()
                .name(productCreateDto.getName())
                .price(productCreateDto.getPrice())
                .active(true)
                .build();
    }
}