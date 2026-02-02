package com.meu_projeto.tickets.dto;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

public record PurchaseRequestDTO(
        @NotNull Long id,
        @NotNull
        @Range(min = 1, max = 6, message = "The number of tickets must be between 1 and 6.")
        Integer quantity
) {
}
