package com.meu_projeto.tickets.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "TB_TICKET")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ticket_seq")
    @SequenceGenerator(name = "ticket_seq", sequenceName = "SEQ_TICKET", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private TicketStatus status;

    @Column(nullable = false)
    private Integer quantity;

}
