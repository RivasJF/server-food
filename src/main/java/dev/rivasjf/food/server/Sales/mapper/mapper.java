package dev.rivasjf.food.server.Sales.mapper;

import dev.rivasjf.food.server.Sales.dto.SaleProductResponseDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.Sales.entity.Sale;
import dev.rivasjf.food.server.Sales.entity.SaleDetails;

import java.util.List;

public class mapper {

    public static SaleProductResponseDto toDto(SaleDetails saleDetails){
        if (saleDetails == null) return null;
        return SaleProductResponseDto.builder()
                .id(saleDetails.getId())
                .name(saleDetails.getProductName())
                .price(saleDetails.getProductPrice())
                .quantity(saleDetails.getQuantity())
                .subtotal(saleDetails.getSubtotal())
                .build();
    }

    public static SaleResponseDto toDto(Sale sale, List<SaleProductResponseDto> saleProductResponseDtos) {
        if (sale == null) return null;
        return SaleResponseDto.builder()
                .id(sale.getId())
                .products(saleProductResponseDtos)
                .discount(sale.getDiscount())
                .total(sale.getTotal())
                .createdAt(sale.getCreatedAt())
                .build();
    }

}
