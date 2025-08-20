package com.alura.forohub.controller;

import com.alura.forohub.dto.RespuestaDTO;
import com.alura.forohub.model.Respuesta;
import com.alura.forohub.model.Topico;
import com.alura.forohub.model.Usuario;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.repository.UsuarioRepository;
import com.alura.forohub.service.RespuestaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/respuestas")
public class RespuestaController {
    @Autowired
    private RespuestaService respuestaService;
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody RespuestaDTO respuestaDTO) {
        Optional<Topico> topicoOpt = topicoRepository.findById(respuestaDTO.getTopicoId());
        Optional<Usuario> autorOpt = usuarioRepository.findById(respuestaDTO.getAutorId());
        if (topicoOpt.isEmpty() || autorOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Tópico o autor no encontrado");
        }
        Respuesta respuesta = new Respuesta();
        respuesta.setMensaje(respuestaDTO.getMensaje());
        respuesta.setTopico(topicoOpt.get());
        respuesta.setAutor(autorOpt.get());
        Respuesta creada = respuestaService.crear(respuesta);
        return ResponseEntity.ok(creada);
    }
}
