package com.proyecto.ticketify.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.LoginRequest;
import com.proyecto.ticketify.model.LoginResponse;
import com.proyecto.ticketify.services.LoginService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/login")
public class LoginController {

    private LoginService service;
    
    public LoginController(LoginService service){
        this.service = service;
    }

    @PostMapping("/verificacion")
    public LoginResponse verificoUsuario(@RequestBody LoginRequest user){
        return service.verificoUsuario(user);
    }

}
