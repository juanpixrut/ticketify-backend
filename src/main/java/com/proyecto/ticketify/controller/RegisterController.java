package com.proyecto.ticketify.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.RegisterRequest;
import com.proyecto.ticketify.model.RegisterResponse;
import com.proyecto.ticketify.services.RegisterService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/registro")
public class RegisterController {

    private RegisterService service;

    public RegisterController(RegisterService service){

        this.service = service;

    }

    @PostMapping()
    public RegisterResponse registroUsuario(@RequestBody RegisterRequest usuario){

        return service.registroUsuario(usuario);
        
    }
    
}
