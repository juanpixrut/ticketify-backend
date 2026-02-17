package com.proyecto.ticketify.model;

import java.util.ArrayList;
import java.util.List;

import com.proyecto.ticketify.model.iaRequest.Content.Part;

public class iaRequest {

    private List<Content> contents;

        public iaRequest(String text) {

        List<Part> parts = new ArrayList<>();
        parts.add(new Part(text));

        List<Content> contents = new ArrayList<>();
        contents.add(new Content(parts));

        this.contents = contents;
    }

            public iaRequest() {
    }

    public List<Content> getContents() {
        return this.contents;
    }

    public static class Content {

        private List<Part> parts;

        public Content(List<Part> parts) {
            this.parts = parts;
        }

        public List<Part> getParts() {
            return this.parts;
        }

        public static class Part {

            private String text;

            public Part(String text) {
                this.text = text;
            }

            public String getText() {
                return this.text;
            }

        }

    }

}
