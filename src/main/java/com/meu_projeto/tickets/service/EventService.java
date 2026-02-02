package com.meu_projeto.tickets.service;

import com.meu_projeto.tickets.domain.Event;
import com.meu_projeto.tickets.dto.EventRequestDTO;
import com.meu_projeto.tickets.exception.CreateEventException;
import com.meu_projeto.tickets.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {
    private final EventRepository eventRepository;

    @Transactional
    public Event createEvent(EventRequestDTO dto) {
        try {
            log.info("Criando um novo evento");
            Event event = new Event();
            event.setName(dto.name());
            event.setCapacity(dto.capacity());
            event.setSoldQuantity(0);

            return eventRepository.save(event);
        } catch (Exception e) {
            log.error("Erro ao criar evento", e.getMessage());
            throw new CreateEventException("Erro ao tentar criar evento: " + e.getMessage());
        }
    }
}
