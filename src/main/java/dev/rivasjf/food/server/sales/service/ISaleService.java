package dev.rivasjf.food.server.sales.service;

import dev.rivasjf.food.server.sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.sales.dto.SaleResponseDto;

public interface ISaleService {

    SaleResponseDto createSale(SaleCreateDto saleCreateDto);
}
