package dev.rivasjf.food.server.Sales.repository;

import dev.rivasjf.food.server.Sales.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
}
