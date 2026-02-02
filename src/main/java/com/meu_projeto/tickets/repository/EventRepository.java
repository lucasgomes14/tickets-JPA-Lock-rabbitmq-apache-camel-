package com.meu_projeto.tickets.repository;

import com.meu_projeto.tickets.domain.Event;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM TB_EVENT t WHERE t.id = :id")
    Optional<Event> findById(Long id);

    @Modifying
    @Query("UPDATE TB_EVENT t SET t.soldQuantity = :soldQuantity WHERE t.id = :id")
    void updateEvent(Long id, Integer soldQuantity);
}
