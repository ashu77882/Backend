package com.cargill.silo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GrainDto {
    @NotBlank(message = "Grain name cannot be blank")
    private String name;
}

