package dev.rivasjf.food.server.SaleSession.mapper;


import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import dev.rivasjf.food.server.SaleSession.dto.SaleSessionResponseDto;

public class mapper {

    public static SaleSessionResponseDto toDto(SaleSession saleSession) {
        if (saleSession == null) return null;
        return SaleSessionResponseDto.builder()
                .id(saleSession.getId())
                .date(saleSession.getDate())
                .openedAt(saleSession.getOpenedAt())
                .closedAt(saleSession.getClosedAt())
                .active(saleSession.isActive())
                .build();
    }

}
