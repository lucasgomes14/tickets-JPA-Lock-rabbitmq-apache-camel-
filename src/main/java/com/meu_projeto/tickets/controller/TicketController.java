package com.meu_projeto.tickets.controller;

import com.meu_projeto.tickets.domain.Event;
import com.meu_projeto.tickets.dto.EventRequestDTO;
import com.meu_projeto.tickets.dto.PurchaseRequestDTO;
import com.meu_projeto.tickets.dto.PurchaseResponseDTO;
import com.meu_projeto.tickets.exception.*;
import com.meu_projeto.tickets.service.EventService;
import com.meu_projeto.tickets.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;
    private final EventService eventService;

    @PostMapping("/purchases")
    public ResponseEntity<PurchaseResponseDTO> purchaseTicket(@RequestBody @Valid PurchaseRequestDTO dto) {
        try {
            PurchaseResponseDTO responseDTO = ticketService.purchaseTicker(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
        } catch (CreateTicketException | UpdateEventException | UpdateStatusException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (EventNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (QuantityException e) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/create-event")
    public ResponseEntity<Event> createEvent(@RequestBody @Valid EventRequestDTO dto) {
        try {
            Event event = eventService.createEvent(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(event);
        } catch (UpdateStatusException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
