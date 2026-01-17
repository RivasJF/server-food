package dev.rivasjf.food.server.SaleSession.service;

import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionCreateDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionUpdateDto;

import java.util.List;

public interface ISaleSessionService {

    SaleSessionResponseDto createSaleSession(SaleSessionCreateDto saleSessionCreateDto);
    List<Product> getAllProductsOfSaleSession(Long saleSessionId);
    SaleSessionResponseDto updateSaleSessionProducts(Long saleSessionId, SaleSessionUpdateDto saleSessionUpdateDto);
    SaleSessionResponseDto closeSaleSession(Long saleSessionId);
    SaleSessionResponseDto getSaleSessionActive();
}