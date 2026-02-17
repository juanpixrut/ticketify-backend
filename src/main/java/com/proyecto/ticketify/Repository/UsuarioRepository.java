package com.proyecto.ticketify.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ticketify.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    
    public Usuario findByEmail(String email);
    
}