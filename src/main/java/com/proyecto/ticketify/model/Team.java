package com.proyecto.ticketify.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Team {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String descripcion;

    @ManyToMany(mappedBy = "teams")
    private List<Usuario> usuarios = new ArrayList<>();

    @OneToMany(mappedBy = "team")
    private List<Ticket> tickets = new ArrayList<>();

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setUsuario(Usuario nuevoUsuario){
        this.usuarios.add(nuevoUsuario);
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getDescripcion(){
        return this.descripcion;
    }

    public List<Usuario> getUsuarios(){
        return this.usuarios;
    }

    public List<Ticket> getTickets(){
        return this.tickets;
    }

    public void setTicket(Ticket nuevoTicket){
        this.tickets.add(nuevoTicket);
    }

    public Long getId(){
        return this.id;
    }

    public void setId(Long id){
        this.id = id;
    }

}
