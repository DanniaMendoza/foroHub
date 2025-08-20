package com.alura.forohub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RespuestaDTO {
    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;
    @NotNull(message = "El id del tópico es obligatorio")
    private Long topicoId;
    @NotNull(message = "El id del autor es obligatorio")
    private Long autorId;

    // getters y setters
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public Long getTopicoId() { return topicoId; }
    public void setTopicoId(Long topicoId) { this.topicoId = topicoId; }
    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }
}
