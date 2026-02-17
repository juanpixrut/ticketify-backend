package com.proyecto.ticketify.model;

public class TicketRequest {

    private Long TeamId;

    private String title;
    private String description;
    private String priority; // LOW | MEDIUM | HIGH
    private String category;
    private String device; // Mobile | Web | Unknown

    public TicketRequest() {

    }

    public Long getTeamId(){
        return TeamId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }


}
