package com.meu_projeto.tickets.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record EventRequestDTO(
        @NotNull @NotEmpty String name,
        @NotNull @Min(value = 1)
        Integer capacity
) {
}
