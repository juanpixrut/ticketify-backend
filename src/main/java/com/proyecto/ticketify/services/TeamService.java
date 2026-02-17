package com.proyecto.ticketify.services;

import org.springframework.stereotype.Service;

import com.proyecto.ticketify.Repository.TeamRepository;
import com.proyecto.ticketify.Repository.UsuarioRepository;
import com.proyecto.ticketify.model.Team;
import com.proyecto.ticketify.model.TeamRequest;
import com.proyecto.ticketify.model.TeamResponse;
import com.proyecto.ticketify.model.Usuario;

@Service
public class TeamService {

    private TeamRepository teamRepo;
    private UsuarioRepository repo;

    public TeamService(TeamRepository teamRepo, UsuarioRepository repo){
        this.teamRepo = teamRepo;
        this.repo = repo;
    }

    public TeamResponse crearTeam(TeamRequest request){

        Long id = request.getId();
        String nombre = request.getNombre();
        String descripcion = request.getDescripcion();

        //busco al usuario (el creador)
        Usuario creador = repo.getReferenceById(id);

        //creo el team
        Team nuevoTeam = new Team();
        nuevoTeam.setNombre(nombre);
        nuevoTeam.setDescripcion(descripcion);
        nuevoTeam.setUsuario(creador);

        //guardo
        teamRepo.save(nuevoTeam);

        //guardo el team en el usuario. y guardo.
        creador.setTeam(nuevoTeam);
        repo.save(creador);

        //devuelvo
        TeamResponse response = new TeamResponse();
        response.setMensaje("Creado con exito");
        response.setNombre(nombre);
        response.setId(id);
        return response;        

    }

}
