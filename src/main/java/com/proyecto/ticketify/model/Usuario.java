package com.proyecto.ticketify.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Usuario {

    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private Integer id;

    private String email;
    private String password;

    @JsonIgnore //PARA EVITAR JSON INFINITO AL PEDIR TEAMS CON USUARIOS DENTRO.
    @ManyToMany
    private List<Team> teams;

    public Usuario() {

    }

    public Usuario(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public Integer getId() {
        return this.id;
    }

    public List<Team> getTeams() {
        return this.teams;
    }

    public void setTeams(List<Team> teams) {
        this.teams = teams;
    }

    public void setTeam(Team teamNuevo) {
        this.teams.add(teamNuevo);
    }

}
