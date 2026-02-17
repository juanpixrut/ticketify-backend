package com.proyecto.ticketify.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.TicketCreateResponse;
import com.proyecto.ticketify.model.TicketRequest;
import com.proyecto.ticketify.services.TicketService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/ticket")
public class TicketController {

    TicketService servicio;

    public TicketController(TicketService serv){
        this.servicio = serv;
    }

    @PostMapping("/crear")
    public TicketCreateResponse crearTicket(@RequestBody TicketRequest request){ //ticketReq tiene q tener toda la info para crearlo.
        return servicio.crearTicket(request);
    }

}


