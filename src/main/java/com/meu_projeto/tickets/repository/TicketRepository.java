package com.meu_projeto.tickets.repository;

import com.meu_projeto.tickets.domain.TicketStatus;
import com.meu_projeto.tickets.domain.Ticket;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TicketRepository extends CrudRepository<Ticket, Integer> {
    @Modifying
    @Query("UPDATE TB_TICKET t SET t.status = :status WHERE t.id = :id")
    Optional<Void> updateStatus(Long id, TicketStatus status);
}
