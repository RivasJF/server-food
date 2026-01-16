package dev.rivasjf.food.server.Product.service;

import dev.rivasjf.food.server.Exeptions.ConflictException;
import dev.rivasjf.food.server.Exeptions.NotFoundException;
import dev.rivasjf.food.server.Product.dto.ProductCreateDto;
import dev.rivasjf.food.server.Product.dto.ProductResponseDto;
import dev.rivasjf.food.server.Product.dto.ProductUpdateDto;
import dev.rivasjf.food.server.Product.entity.Product;
import dev.rivasjf.food.server.Product.mapper.mapper;
import dev.rivasjf.food.server.Product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService implements IProductService{

    final private ProductRepository repo;
    public ProductService(ProductRepository repo) { this.repo = repo; }


    @Override
    public List<ProductResponseDto> getAllProductsActive() {
        return repo.findByActiveTrue().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto createProduct(ProductCreateDto productCreateDto) {
        if (repo.findByName(productCreateDto.name()).isPresent()) {
            throw new ConflictException("Product with name " + productCreateDto.name() + " already exists");
        }
        Product newProduct = mapper.toEntity(productCreateDto);
        return mapper.toDto(repo.save(newProduct));
    }

    @Override
    public ProductResponseDto updateProduct(Long productId, ProductUpdateDto productUpdateDto) {
        Product product = repo.findById(productId)
                .orElseThrow(() -> new NotFoundException("Not found Product with id: "+productId));
        
        repo.findByName(productUpdateDto.name()).ifPresent(existingProduct -> {
            if (!existingProduct.getId().equals(productId)) {
                throw new ConflictException("Product with name " + productUpdateDto.name() + " already exists");
            }
        });

        productUpdateDto.applyPatch(product);
        return mapper.toDto(repo.save(product));
    }

    @Override
    public String deleteProduct(Long productId) {
        Product producto = repo.findById(productId)
                        .orElseThrow(() -> new NotFoundException("Not found Product with id: "+productId));
        producto.setActive(false);
        repo.save(producto);
        return "Product deleted successfully";
    }
}