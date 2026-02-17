package com.proyecto.ticketify.model;

import java.util.ArrayList;
import java.util.List;

import tools.jackson.databind.ObjectMapper;

public class TicketDTO {

    private String title;
    private String description;
    private String priority; // LOW | MEDIUM | HIGH
    private String category;
    private String device; // Mobile | Web | Unknown

    public TicketDTO() {
        // constructor vacío para Jackson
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

    public static TicketDTO fromEntity(iaResponse response) {

        if (response == null || response.getCandidates() == null || response.getCandidates().isEmpty()) {
            throw new RuntimeException("IA no devolvió candidates");
        }

        try {
            // Extraer el texto generado por la ia
            String rawText = response
                    .getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();

            // limpieza
            String cleanedJson = rawText
                    .replaceAll("(?s)```json", "")
                    .replaceAll("```", "")
                    .trim();

            // 2. Parsear ese JSON a TicketDTO
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(cleanedJson, TicketDTO.class);

        } catch (Exception e) {
            throw new RuntimeException("Error al convertir respuesta de IA a TicketDTO", e);
        }
    }

    public static List<TicketDTO> ListFrom(List<Ticket> lista){
        List<TicketDTO> listaDTOs = new ArrayList<>();
        int index = 0;

        do{

            TicketDTO ticketNuevo = new TicketDTO();
              ticketNuevo.setTitle(lista.get(index).getTitle());
              ticketNuevo.setDescription(lista.get(index).getDescription());
              ticketNuevo.setPriority(lista.get(index).getPriority()); 
              ticketNuevo.setCategory(lista.get(index).getCategory());
              ticketNuevo.setDevice(lista.get(index).getDevice());

            listaDTOs.add(ticketNuevo);
            index = index++;

        }while(index >= lista.size());

        return listaDTOs;

    }

}