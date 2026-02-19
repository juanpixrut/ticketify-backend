package com.proyecto.ticketify.services;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.proyecto.ticketify.model.TextRequest;
import com.proyecto.ticketify.model.TicketDTO;
import com.proyecto.ticketify.model.iaRequest;
import com.proyecto.ticketify.model.iaResponse;

import reactor.core.publisher.Mono;

@Service
public class iaService {

    private String API_KEY = "AIzaSyDQ6tvRW1Y4nT_FmDg5QkJWngIUqA5wVs8";
    private String url = "https://generativelanguage.googleapis.com/v1beta/models/gemma-3-4b-it:generateContent?key="+ API_KEY;
    private WebClient client = WebClient.create();

    public TicketDTO textToTicket(TextRequest Textrequest) {

        String userText = Textrequest.getText();
        Long teamId = Textrequest.getTeamId(); //SIN USO AHORA.

        String prompt = buildPrompt(userText);
        iaRequest request = new iaRequest(prompt);

        iaResponse response = client.post().uri(url).bodyValue(request).retrieve().onStatus(status -> status.value() == 429, resp -> Mono.error(new IllegalStateException("IA_RATE_LIMIT"))).bodyToMono(iaResponse.class).block();
        TicketDTO ticket = TicketDTO.fromEntity(response);

        ticket.setTeamId(teamId);
        return ticket;

    }

    public String buildPrompt(String userText) {
        return """
                Convertí el siguiente mensaje en un ticket de soporte en formato JSON.
                Devolvé SOLO JSON válido, sin texto adicional.
                NO agregues texto antes ni después.
                NO agregues explicaciones.

                Campos:
                - title
                - description
                - priority (LOW | MEDIUM | HIGH)
                - category
                - device (Mobile | Web | Unknown)

                Mensaje:
                "%s"
                """.formatted(userText);
    }

}
