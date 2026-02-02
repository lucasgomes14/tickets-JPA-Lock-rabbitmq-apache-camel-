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
        log.info("Iniciando purchaseTicker");
        try {
            Ticket ticket = ticketRepository.save(createTicket(dto.quantity()));
            Event event = findEventById(dto.id());
            int stipulatedQuantity = verifySoldQuantity(event, dto.quantity());
            updateSoldEvent(event, stipulatedQuantity);
            updateStatus(ticket, TicketStatus.CONFIRMED);

            return new PurchaseResponseDTO(event.getId(), ticket.getId(), ticket.getStatus(), ticket.getQuantity());
        } catch (Exception e) {
            log.error("Erro ao criar Ticket", e);
            throw new CreateTicketException("Erro ao criar Ticket");
        }
    }

    private Ticket createTicket(Integer quantity) {
        Ticket ticket = new Ticket();
        ticket.setQuantity(quantity);
        ticket.setStatus(TicketStatus.NOT_CONFIRMED);

        return ticket;
    }

    private Event findEventById(Long id) {
        log.info("Procurando evento");
        return eventRepository.findById(id).orElseThrow(() -> {
            log.error("Evento não encontrado");
            return new EventNotFoundException("Evento não encontrado");
        });
    }

    private int verifySoldQuantity(Event event, int quantityTicket) {
        log.info("Checando a quantidade de ingressos");
        int stipulatedQuantity = event.getSoldQuantity() + quantityTicket;

        if (stipulatedQuantity > event.getCapacity()) {
            log.error("Quantidade de ingresso que o usuário quer comprar é maior que a quantidade disponível");
            throw new QuantityException("Quantidade de ingresso que o usuário quer comprar é maior que a quantidade disponível");
        }

        return stipulatedQuantity;
    }

    private void updateSoldEvent(Event event, Integer quantity) {
        try {
            log.info("Atualizando quantidade de ingressos vendidos");
            eventRepository.updateEvent(event.getId(), quantity);
            event.setSoldQuantity(quantity);
        } catch (Exception e) {
            log.error("Erro ao atualizar evento", e);
            throw new UpdateEventException("Erro ao atualizar evento" + e.getMessage());
        }
    }

    private void updateStatus(Ticket ticket, TicketStatus status) {
        try {
            log.info("confirmando ingresso");
            ticketRepository.updateStatus(ticket.getId(), TicketStatus.CONFIRMED);
            ticket.setStatus(status);
        } catch (Exception e) {
            log.error("Erro ao atualizar status", e);
            throw new UpdateStatusException("Erro ao atualizar status" + e.getMessage());
        }
    }
}
