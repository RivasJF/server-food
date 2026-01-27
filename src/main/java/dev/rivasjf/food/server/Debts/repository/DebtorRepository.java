package dev.rivasjf.food.server.Debts.repository;

import dev.rivasjf.food.server.Debts.entity.Debtor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DebtorRepository extends JpaRepository<Debtor, Long> {
    Debtor getByName(String name);
}
