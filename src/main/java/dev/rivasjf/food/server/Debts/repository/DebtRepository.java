package dev.rivasjf.food.server.Debts.repository;

import dev.rivasjf.food.server.Debts.entity.Debt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DebtRepository extends JpaRepository<Debt, Long> {
}
