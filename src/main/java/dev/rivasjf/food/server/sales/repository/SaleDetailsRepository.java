package dev.rivasjf.food.server.sales.repository;

import dev.rivasjf.food.server.sales.entity.Sale;
import dev.rivasjf.food.server.sales.entity.SaleDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleDetailsRepository extends JpaRepository<SaleDetails, Long> {
}
