package com.proyecto.ticketify.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.ticketify.Repository.UsuarioRepository;
import com.proyecto.ticketify.model.Team;
import com.proyecto.ticketify.model.Usuario;

@Service
public class UsuarioService {

    @Autowired UsuarioRepository repo;

    public List<Team> getUserTeams(Long id){

        Usuario user = repo.getReferenceById(id);

        List<Team> lista = user.getTeams();

        return lista;

    }

}
