package com.proyecto.ticketify.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.TextRequest;
import com.proyecto.ticketify.model.TicketDTO;
import com.proyecto.ticketify.services.iaService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ia")
public class iaController {

    private iaService servicio;

    public iaController(iaService servicio){
        this.servicio = servicio;
    }

    @PostMapping("/ticket")
    public TicketDTO textToTicket(@RequestBody TextRequest request){
        return servicio.textToTicket(request.getText());
    }

}
