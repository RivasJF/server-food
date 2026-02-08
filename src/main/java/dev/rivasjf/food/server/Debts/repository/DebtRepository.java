package dev.rivasjf.food.server.Debts.repository;

import dev.rivasjf.food.server.Debts.entity.Debt;
import dev.rivasjf.food.server.Debts.entity.Debtor;
import dev.rivasjf.food.server.Debts.entity.DebtsStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DebtRepository extends JpaRepository<Debt, Long> {
    List<Debt> findByDebtorIdAndStatusInOrderByDateAsc(Long debtorId, List<DebtsStatus> statuses);
    List<Debt> findByDebtorInAndStatusIn(List<Debtor> debtors, List<DebtsStatus> statuses);
}
