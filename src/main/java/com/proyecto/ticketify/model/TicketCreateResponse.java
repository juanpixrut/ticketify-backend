package com.proyecto.ticketify.model;

public class TicketCreateResponse {

    private Long id;
    private String nombre;
    private String mensaje;

    // getters y setters.

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return this.mensaje;
    }

        public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }


}
