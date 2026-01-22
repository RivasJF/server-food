package dev.rivasjf.food.server.Sales.service;

import dev.rivasjf.food.server.Sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;

public interface ISaleService {

    SaleResponseDto createSale(SaleCreateDto saleCreateDto);
}
