package com.meu_projeto.tickets.service;

import com.meu_projeto.tickets.domain.Event;
import com.meu_projeto.tickets.domain.Ticket;
import com.meu_projeto.tickets.domain.TicketStatus;
import com.meu_projeto.tickets.dto.PurchaseRequestDTO;
import com.meu_projeto.tickets.dto.PurchaseResponseDTO;
import com.meu_projeto.tickets.exception.*;
import com.meu_projeto.tickets.repository.EventRepository;
import com.meu_projeto.tickets.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketService {
    private final EventRepository eventRepository;
    private final TicketRepository ticketRepository;

    @Transactional
    public PurchaseResponseDTO purchaseTicker(PurchaseRequestDTO dto) {
        log.info("Iniciando compra para o evento ID: {}", dto.id());
        Event event = eventRepository.findById(dto.id())
                .orElseThrow(() -> new EventNotFoundException("Evento não encontrado"));

        int requestQuantity = dto.quantity();
        int newSoldQuantity = requestQuantity + event.getSoldQuantity();

        if (newSoldQuantity > event.getCapacity()) {
            throw new QuantityException("Não há ingressos suficientes: Disponível: " + (event.getCapacity() - event.getSoldQuantity()));
        }

        event.setSoldQuantity(newSoldQuantity);

        Ticket ticket = new Ticket();
        ticket.setStatus(TicketStatus.CONFIRMED);
        ticket.setQuantity(requestQuantity);

        ticketRepository.save(ticket);

        log.info("Compra realizada com sucesso, ticket ID: {}", ticket.getId());

        return new PurchaseResponseDTO(event.getId(), ticket.getId(), ticket.getStatus(), ticket.getQuantity());
    }
}
