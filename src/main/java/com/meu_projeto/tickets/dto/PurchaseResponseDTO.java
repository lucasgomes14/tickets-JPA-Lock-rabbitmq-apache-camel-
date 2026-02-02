package com.meu_projeto.tickets.dto;

import com.meu_projeto.tickets.domain.TicketStatus;

public record PurchaseResponseDTO(
        Long eventID,
        Long ticketID,
        TicketStatus status,
        Integer quantity
) {
}
