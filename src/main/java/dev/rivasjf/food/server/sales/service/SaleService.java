package dev.rivasjf.food.server.sales.service;

import dev.rivasjf.food.server.Exeptions.ConflictException;
import dev.rivasjf.food.server.Exeptions.NotFoundException;
import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.Product.repository.ProductRepository;
import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import dev.rivasjf.food.server.SaleSession.repository.SaleSessionRepository;
import dev.rivasjf.food.server.sales.dto.SaleProductCreateDto;
import dev.rivasjf.food.server.sales.dto.SaleProductResponseDto;
import dev.rivasjf.food.server.sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.sales.entity.Sale;
import dev.rivasjf.food.server.sales.entity.SaleDetails;
import dev.rivasjf.food.server.sales.mapper.mapper;
import dev.rivasjf.food.server.sales.repository.SaleDetailsRepository;
import dev.rivasjf.food.server.sales.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SaleService implements ISaleService {

    final private ProductRepository repoProducts;
    final private SaleRepository repoSales;
    final private SaleDetailsRepository repoSaleDetails;
    final private SaleSessionRepository repoSaleSession;

    public SaleService(ProductRepository repoProducts,
                       SaleRepository repoSales,
                       SaleDetailsRepository repoSaleDetails,
                       SaleSessionRepository repoSaleSession) {
        this.repoProducts = repoProducts;
        this.repoSales = repoSales;
        this.repoSaleDetails = repoSaleDetails;
        this.repoSaleSession = repoSaleSession;
    }

    @Override
    public SaleResponseDto createSale(SaleCreateDto saleCreateDto) {

        SaleSession saleSession = repoSaleSession.findByActiveTrue();
        if (saleSession == null) {
            throw new NotFoundException("No se encontro ninguna session activa");
        }

        List<Long> productIds = saleCreateDto.products().stream()
                .map(SaleProductCreateDto::id)
                .toList();

        List<Product> listProducts = repoProducts.findAllById(productIds);

        if (productIds.size() != listProducts.size()){
            throw new ConflictException("Uno o más productos no existen");
        }

        Map<Long, Integer> productQuantityMap = saleCreateDto.products().stream()
                .collect(Collectors.toMap(SaleProductCreateDto::id, SaleProductCreateDto::quantity));

        List<SaleDetails> saleDetailsList = listProducts.stream()
                .map(product -> {
                    Integer quantity = productQuantityMap.get(product.getId());
                    BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(quantity));
                    return SaleDetails.builder()
                            .productName(product.getName())
                            .productPrice(product.getPrice())
                            .quantity(quantity)
                            .subtotal(subtotal)
                            .product(product)
                            .build();
                })
                .toList();

        BigDecimal total = saleDetailsList.stream()
                .map(SaleDetails::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal finalTotal = total.subtract(saleCreateDto.discount());

        Sale newSale = Sale.builder()
                .discount(saleCreateDto.discount())
                .total(finalTotal)
                .createdAt(LocalDateTime.now())
                .saleSession(saleSession)
                .build();
        
        Sale savedSale = repoSales.save(newSale);

        saleDetailsList.forEach(saleDetail -> saleDetail.setSale(savedSale));

        repoSaleDetails.saveAll(saleDetailsList);

        List<SaleProductResponseDto> productsResponse = saleDetailsList.stream()
                .map(mapper::toDto)
                .toList();

        return mapper.toDto(savedSale, productsResponse);
    }
}
