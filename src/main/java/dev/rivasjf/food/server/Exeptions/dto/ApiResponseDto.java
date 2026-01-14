package dev.rivasjf.food.server.Exeptions.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
public record ApiResponseDto<T> (
    boolean success,
    T data,
    ApiError error,
    LocalDateTime timestamp
) {}
