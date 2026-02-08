package dev.rivasjf.food.server.Debts.service;

import dev.rivasjf.food.server.Debts.dto.*;

import java.math.BigDecimal;
import java.util.List;

public interface IDebtService {
    DebtDataResponseDto createDebt(DebtCreateDto debtCreateDto);
    List<DebtorResponseDto> getAllDebtors();
    DebtTotalResponseDto getTotalDebts();
    List<DebtorWithDebtsResponseDto> getAllActiveDebtorsWithPendingOrPartialDebts();
    DebtorWithDebtsResponseDto getDebtorWithDebts(Long debtorId);
    DebtorWithDebtsResponseDto paidDebts(DebtsPayCreateDto debtsPayCreateDto);
}
