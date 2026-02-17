package com.proyecto.ticketify.model;

public class LoginResponse {

    private Integer id;
    private String email;
    private String mensaje;

    public LoginResponse(){

    }

    public Integer getId(){
        return this.id;
    }

    public String getMensaje(){
        return this.mensaje;
    }

    public String getEmail(){
        return this.email;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public void setMensaje(String mensaje){
        this.mensaje = mensaje;
    }

    public void setEmail(String email){
        this.email = email;
    }
    
}
