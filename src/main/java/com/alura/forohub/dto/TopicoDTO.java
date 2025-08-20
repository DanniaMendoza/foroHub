package com.alura.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public class TopicoDTO {
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;

    // getters y setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
