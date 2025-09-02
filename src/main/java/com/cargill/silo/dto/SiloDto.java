package com.cargill.silo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SiloDto {
    @NotBlank(message = "Location cannot be blank")
    private String location;

    @Min(value = 1, message = "Max capacity must be at least 1")
    private double maxCapacity;
}

