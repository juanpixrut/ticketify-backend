package com.proyecto.ticketify.services;

import org.springframework.stereotype.Service;

import com.proyecto.ticketify.Repository.UsuarioRepository;
import com.proyecto.ticketify.model.RegisterRequest;
import com.proyecto.ticketify.model.RegisterResponse;
import com.proyecto.ticketify.model.Usuario;

@Service
public class RegisterService {

    private UsuarioRepository UserRepo;

    public RegisterService(UsuarioRepository repo) {
        this.UserRepo = repo;
    }

    public RegisterResponse registroUsuario(RegisterRequest user){

        //valido lo que viene.
        if(user == null || user.getEmail() == null){
            RegisterResponse respuesta = new RegisterResponse();
            respuesta.setId(null);
            respuesta.setMensaje("Error: Email obligatorio");
            return respuesta;
        }

        //verifico existencia.
        String email = user.getEmail();
        Usuario usuarioBuscado = null;
        usuarioBuscado = UserRepo.findByEmail(email);

        if(usuarioBuscado == null){ //si no lo encontro
            Usuario usuarioNuevo = new Usuario();
            usuarioNuevo.setEmail(email);
            usuarioNuevo.setPassword(user.getPassword());

            UserRepo.save(usuarioNuevo);

            RegisterResponse respuesta = new RegisterResponse();
            //lo busco en la bd para conseguir el id.
            Integer id = UserRepo.findByEmail(email).getId();
            respuesta.setId(id);
            respuesta.setMensaje("Exito: Usuario Registrado");
            return respuesta;

        }else{

            RegisterResponse respuesta = new RegisterResponse();
            respuesta.setId(null);
            respuesta.setMensaje("Error: Usuario existente");
            return respuesta;

        }

    }

}
