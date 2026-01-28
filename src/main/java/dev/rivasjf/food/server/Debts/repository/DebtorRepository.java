package dev.rivasjf.food.server.Debts.repository;

import dev.rivasjf.food.server.Debts.entity.Debtor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DebtorRepository extends JpaRepository<Debtor, Long> {
    Debtor getByName(String name);

    @Query("SELECT d FROM Debtor d WHERE d.active = true")
    List<Debtor> findAllActive();
}
