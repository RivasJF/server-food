package dev.rivasjf.food.server.Product.repository;

import dev.rivasjf.food.server.Product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByActiveTrue();
    Optional<Product> findByName(String name);
}