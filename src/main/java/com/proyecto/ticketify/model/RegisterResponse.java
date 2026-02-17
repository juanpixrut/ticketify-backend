package com.proyecto.ticketify.model;

public class RegisterResponse {
    
    private Integer id;
    private String mensaje;

    public RegisterResponse(){

    }

    public Integer getId(){
        return this.id;
    }

    public String getMensaje(){
        return this.mensaje;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public void setMensaje(String mensaje){
        this.mensaje = mensaje;
    }

}
