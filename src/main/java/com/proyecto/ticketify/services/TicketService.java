package com.proyecto.ticketify.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.ticketify.Repository.TeamRepository;
import com.proyecto.ticketify.Repository.TicketRepository;
import com.proyecto.ticketify.model.Team;
import com.proyecto.ticketify.model.Ticket;
import com.proyecto.ticketify.model.TicketCreateResponse;
import com.proyecto.ticketify.model.TicketDTO;
import com.proyecto.ticketify.model.TicketRequest;

@Service
public class TicketService {

    private TicketRepository repo;

    private TeamRepository teamRepo;

    public TicketService(TicketRepository repo, TeamRepository teamRepo){
        this.repo = repo;
        this.teamRepo = teamRepo;
    }

    public TicketCreateResponse crearTicket(TicketRequest request){

        Long teamId = request.getTeamId();

        Team teamBuscado = teamRepo.getReferenceById(teamId);

        Ticket nuevoTicket = new Ticket();
        nuevoTicket.setCategory(request.getCategory());
        nuevoTicket.setDescription(request.getDescription());
        nuevoTicket.setDevice(request.getDevice());
        nuevoTicket.setPriority(request.getPriority());
        nuevoTicket.setTitle(request.getTitle());
        nuevoTicket.setTeam(teamBuscado);

        repo.save(nuevoTicket);

        TicketCreateResponse respuesta = new TicketCreateResponse();
        respuesta.setId(teamId);
        respuesta.setMensaje("Creado con exito");
        respuesta.setNombre(request.getTitle());

        return respuesta;

    }

    public List<TicketDTO> listarTickets(Long teamId){
    List<Ticket> tickets = repo.findAllByTeamId(teamId);
    return TicketDTO.listFrom(tickets);
    }

    public TicketCreateResponse guardarTicket(TicketDTO ticketCreadoAI){
        Long teamId = ticketCreadoAI.getTeamId();
        Team teamBuscado = teamRepo.getReferenceById(teamId);

        Ticket nuevoTicket = new Ticket();
        nuevoTicket.setCategory(ticketCreadoAI.getCategory());
        nuevoTicket.setDescription(ticketCreadoAI.getDescription());
        nuevoTicket.setDevice(ticketCreadoAI.getDevice());
        nuevoTicket.setPriority(ticketCreadoAI.getPriority());
        nuevoTicket.setTitle(ticketCreadoAI.getTitle());
        nuevoTicket.setTeam(teamBuscado);

        repo.save(nuevoTicket);

        TicketCreateResponse respuesta = new TicketCreateResponse();
        respuesta.setId(teamId);
        respuesta.setMensaje("Creado con exito");
        respuesta.setNombre(ticketCreadoAI.getTitle());

        return respuesta;

    }


}
