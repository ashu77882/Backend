package com.cargill.silo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransactionRequestDto {
    @NotNull(message = "Silo ID cannot be null")
    private Long siloId;

    @NotNull(message = "Grain ID cannot be null")
    private Long grainId;

    @Min(value = 1, message = "Quantity must be a positive value")
    private double quantity;
}

