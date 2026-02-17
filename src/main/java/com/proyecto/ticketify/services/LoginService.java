package com.proyecto.ticketify.services;

import org.springframework.stereotype.Service;

import com.proyecto.ticketify.Repository.UsuarioRepository;
import com.proyecto.ticketify.model.LoginRequest;
import com.proyecto.ticketify.model.LoginResponse;
import com.proyecto.ticketify.model.Usuario;

@Service
public class LoginService {

    private UsuarioRepository UserRepo;

    public LoginService(UsuarioRepository repo){
        this.UserRepo = repo;
    }

    public LoginResponse verificoUsuario(LoginRequest user){
        //verifico existencia.
        String email = user.getEmail();
        boolean encontro = false;
        boolean autorizado = false;

        Usuario usuario = UserRepo.findByEmail(email);
        if(usuario != null){
            encontro = true;
        }

        //si encontro, verifico pass.
        if(encontro == true){
            if(usuario.getPassword().equals(user.getPassword())){
                autorizado = true;
            }else{
                autorizado = false;
            }
        }else{
        //si no existe.
        LoginResponse respuesta = new LoginResponse();
        respuesta.setId(null);
        respuesta.setEmail(null);
        respuesta.setMensaje("Usuario no registrado");
        return respuesta;
        }

        //creo la respuesta.
        LoginResponse respuesta = new LoginResponse();

        //si fue autorizado
        
        if(autorizado == true){
            Integer id = usuario.getId();
            String emailUsuario = usuario.getEmail();
            respuesta.setId(id);
            respuesta.setEmail(emailUsuario);
            respuesta.setMensaje("Autorizado");
            return respuesta;
        }

        //si no fue autorizado.
        respuesta.setId(null);
        respuesta.setMensaje("No Autorizado");
        return respuesta;

    }




}
