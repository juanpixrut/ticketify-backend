package com.proyecto.ticketify.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.TeamRequest;
import com.proyecto.ticketify.model.TeamResponse;
import com.proyecto.ticketify.model.TicketDTO;
import com.proyecto.ticketify.services.TeamService;
import com.proyecto.ticketify.services.TicketService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/team")
public class TeamController {

    private TeamService servicio;

    public TicketService ticketService;

    public TeamController(TeamService service, TicketService ticketService){
        this.servicio = service;
        this.ticketService = ticketService;
    }

    @PostMapping("/crear")
    public TeamResponse crearTeam(@RequestBody TeamRequest request){

        return servicio.crearTeam(request);

    }

    @GetMapping("/{teamId}/tickets")
    public List<TicketDTO> listarTickets(@PathVariable Long teamId){
        return ticketService.listarTickets(teamId);
    }
    
}
