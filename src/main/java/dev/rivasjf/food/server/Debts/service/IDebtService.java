package dev.rivasjf.food.server.Debts.service;

import dev.rivasjf.food.server.Debts.dto.DebtCreateDto;
import dev.rivasjf.food.server.Debts.dto.DebtDataResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorResponseDto;

public interface IDebtService {
    DebtDataResponseDto createDebt(DebtCreateDto debtCreateDto);
    DebtorResponseDto getAllDebtors();
}
