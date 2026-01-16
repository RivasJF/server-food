package dev.rivasjf.food.server.SaleSession.repository;

import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface SaleSessionRepository extends JpaRepository<SaleSession, Long> {

    SaleSession findByActiveTrue();

    boolean existsByDate(LocalDate date);
}
