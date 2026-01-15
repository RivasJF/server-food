package dev.rivasjf.food.server.SaleSession.service;

import dev.rivasjf.food.server.SaleSession.dto.SaleSessionCreateDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;

public interface ISaleSessionService {

    SaleSessionResponseDto createSaleSession(SaleSessionCreateDto saleSessionCreateDto);
}
