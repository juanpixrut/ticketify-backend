package com.proyecto.ticketify.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.ticketify.model.Team;
import com.proyecto.ticketify.services.UsuarioService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UsuarioController {

    private UsuarioService servicio;

    public UsuarioController(UsuarioService servicio){
        this.servicio = servicio;
    }

    @GetMapping("/team/{id}")
    public List<Team> getUserTeams(@PathVariable Long id){

        return servicio.getUserTeams(id);

    }


    
}