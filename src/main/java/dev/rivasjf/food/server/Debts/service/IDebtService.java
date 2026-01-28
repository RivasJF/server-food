package dev.rivasjf.food.server.Debts.service;

import dev.rivasjf.food.server.Debts.dto.DebtCreateDto;
import dev.rivasjf.food.server.Debts.dto.DebtDataResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtTotalResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorWithDebtsResponseDto;

import java.util.List;

public interface IDebtService {
    DebtDataResponseDto createDebt(DebtCreateDto debtCreateDto);
    List<DebtorResponseDto> getAllDebtors();
    DebtTotalResponseDto getTotalDebts();
    List<DebtorWithDebtsResponseDto> getAllActiveDebtorsWithPendingOrPartialDebts();
    DebtorWithDebtsResponseDto getDebtorWithDebts(Long debtorId);
}
