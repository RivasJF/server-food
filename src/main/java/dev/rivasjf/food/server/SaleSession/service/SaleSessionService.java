package dev.rivasjf.food.server.SaleSession.service;

import dev.rivasjf.food.server.Exeptions.ConflictException;
import dev.rivasjf.food.server.Exeptions.NotFoundException;
import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.Product.repository.ProductRepository;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionCreateDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionUpdateDto;
import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import dev.rivasjf.food.server.SaleSession.entity.SaleSessionProducts;
import dev.rivasjf.food.server.SaleSession.mapper.mapper;
import dev.rivasjf.food.server.SaleSession.repository.SaleSessionProductsRepository;
import dev.rivasjf.food.server.SaleSession.repository.SaleSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaleSessionService implements ISaleSessionService{

    final private SaleSessionRepository repoSaleSession;
    final private SaleSessionProductsRepository repoSaleSessionProducts;
    final private ProductRepository repoProduct;
    public SaleSessionService(SaleSessionRepository repoSaleSession,
                              SaleSessionProductsRepository repoSaleSessionProducts,
                              ProductRepository repoProduct) {
        this.repoSaleSession = repoSaleSession;
        this.repoSaleSessionProducts = repoSaleSessionProducts;
        this.repoProduct = repoProduct;
    }

    @Override
    @Transactional
    public SaleSessionResponseDto createSaleSession(SaleSessionCreateDto saleSessionCreateDto) {

        if (repoSaleSession.findByActiveTrue() != null ){
            throw new ConflictException("Ya existe session");
        }

        if (repoSaleSession.existsByDate(LocalDate.now())) {
            throw new ConflictException("Ya existe session");
        }

        SaleSession session = SaleSession.builder()
                .date(LocalDate.now())
                .openedAt(LocalDateTime.now())
                .active(true)
                .build();

        SaleSession newSession = repoSaleSession.save(session);

        List<Product> ListProducts = repoProduct.findAllById(saleSessionCreateDto.productIds());

        if(saleSessionCreateDto.productIds().size() != ListProducts.size()){
            throw new ConflictException("Uno o más productos no existen");
        }

        List<SaleSessionProducts> relations = ListProducts.stream()
                .map(product -> SaleSessionProducts.builder()
                        .saleSession(newSession)
                        .product(product)
                        .build())
                .toList();
        repoSaleSessionProducts.saveAll(relations);

        return mapper.toDto(newSession);
    }

    @Override
    public List<Product> getAllProductsOfSaleSession(Long saleSessionId) {
        SaleSession saleSession = repoSaleSession.findById(saleSessionId)
                .orElseThrow(() -> new NotFoundException("Not found SaleSession with id: "+saleSessionId));

        List<SaleSessionProducts> relations = repoSaleSessionProducts.findBySaleSession(saleSession);

        return relations.stream()
                .map(SaleSessionProducts::getProduct)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SaleSessionResponseDto updateSaleSessionProducts(Long saleSessionId, SaleSessionUpdateDto saleSessionUpdateDto) {
        SaleSession saleSession = repoSaleSession.findById(saleSessionId)
                .orElseThrow(() -> new NotFoundException("Not found SaleSession with id: " + saleSessionId));

        if (!saleSession.isActive()) {
            throw new ConflictException("Cannot update a closed session");
        }

        // 1. Eliminar productos existentes de la sesión
        List<SaleSessionProducts> existingProducts = repoSaleSessionProducts.findBySaleSession(saleSession);
        repoSaleSessionProducts.deleteAll(existingProducts);

        // 2. Obtener los nuevos productos
        List<Product> newProducts = repoProduct.findAllById(saleSessionUpdateDto.productIds());
        if (saleSessionUpdateDto.productIds().size() != newProducts.size()) {
            throw new ConflictException("One or more products do not exist");
        }

        // 3. Crear las nuevas relaciones guardando el snapshot de nombre y precio
        List<SaleSessionProducts> newRelations = newProducts.stream()
                .map(product -> SaleSessionProducts.builder()
                        .saleSession(saleSession)
                        .product(product)
                        .build())
                .toList();
        
        repoSaleSessionProducts.saveAll(newRelations);

        return mapper.toDto(saleSession);
    }

    @Override
    public SaleSessionResponseDto closeSaleSession(Long saleSessionId) {
        SaleSession saleSession = repoSaleSession.findById(saleSessionId)
                .orElseThrow(() -> new NotFoundException("Not found SaleSession with id: " + saleSessionId));
        if (!saleSession.isActive()) {
            throw new ConflictException("Cannot close a closed session");
        }
        saleSession.setActive(false);
        saleSession.setClosedAt(LocalDateTime.now());
        repoSaleSession.save(saleSession);
        return mapper.toDto(saleSession);
    }

    @Override
    public SaleSessionResponseDto getSaleSessionActive() {
        SaleSession saleSession = repoSaleSession.findByActiveTrue();
        if (saleSession == null) {
            throw new NotFoundException("No se encontro ninguna session activa");
        }
        return mapper.toDto(saleSession);
    }
}