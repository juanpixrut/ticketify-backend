package com.proyecto.ticketify.model;

public class TeamRequest {
    
    private Long id;
    private String nombre;
    private String descripcion;

    // getters y setters.

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

        public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }
    
}
