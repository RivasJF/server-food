package dev.rivasjf.food.server.Exeptions.dto;

import lombok.*;

@Builder
public record ApiError (
    String code,
    String message,
    Object details
) {}
