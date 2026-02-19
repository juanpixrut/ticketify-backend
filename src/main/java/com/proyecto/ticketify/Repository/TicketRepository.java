package com.proyecto.ticketify.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ticketify.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long>{
    
    public List<Ticket> findAllByTeamId(Long teamId);

}
