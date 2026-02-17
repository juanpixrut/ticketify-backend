package com.proyecto.ticketify.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.ticketify.model.Team;

public interface TeamRepository extends JpaRepository<Team, Long>{

    public Team findByNombre(String nombre);

    public boolean existsByNombreAndUsuarios_Id(String nombre, Integer userId);
    
}
