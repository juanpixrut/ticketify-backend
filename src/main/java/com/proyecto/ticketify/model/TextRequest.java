package com.proyecto.ticketify.model;

public class TextRequest {
    
    private Long TeamId;
    private String text;

    public TextRequest() {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTeamId(Long id){
        this.TeamId = id;
    }

    public Long getTeamId(){
        return this.TeamId;
    }

}
