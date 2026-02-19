package com.proyecto.ticketify.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.TextRequest;
import com.proyecto.ticketify.model.TicketCreateResponse;
import com.proyecto.ticketify.model.TicketDTO;
import com.proyecto.ticketify.services.TicketService;
import com.proyecto.ticketify.services.iaService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ia")
public class iaController {

    private iaService servicioAI;
    private TicketService servicioTicket;

    public iaController(iaService servicio, TicketService servicioTicket){
        this.servicioAI = servicio;
        this.servicioTicket = servicioTicket;
    }

    @PostMapping("/ticket")
    public TicketCreateResponse textToTicket(@RequestBody TextRequest request){
        TicketDTO ticketCreadoAI = servicioAI.textToTicket(request);
        return servicioTicket.guardarTicket(ticketCreadoAI);
    }

}
