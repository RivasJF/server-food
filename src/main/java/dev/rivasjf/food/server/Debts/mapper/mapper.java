package dev.rivasjf.food.server.Debts.mapper;

import dev.rivasjf.food.server.Debts.dto.DebtResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorResponseDto;
import dev.rivasjf.food.server.Debts.entity.Debt;
import dev.rivasjf.food.server.Debts.entity.Debtor;

public class mapper {

    public static DebtorResponseDto toDto (Debtor debtor) {
        return DebtorResponseDto.builder()
                .id(debtor.getId())
                .name(debtor.getName())
                .active(debtor.getActive())
                .build();
    }

    public static DebtResponseDto toDto (Debt debt) {
        return DebtResponseDto.builder()
                .id(debt.getId())
                .amount(debt.getAmount())
                .date(debt.getDate())
                .status(debt.getStatus())
                .build();
    }
}
