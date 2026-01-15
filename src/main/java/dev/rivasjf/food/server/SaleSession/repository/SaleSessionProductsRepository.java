package dev.rivasjf.food.server.SaleSession.repository;

import dev.rivasjf.food.server.SaleSession.entity.SaleSessionProducts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleSessionProductsRepository extends JpaRepository<SaleSessionProducts, Long> {
}
