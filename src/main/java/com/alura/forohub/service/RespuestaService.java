package com.alura.forohub.service;

import com.alura.forohub.model.Respuesta;
import com.alura.forohub.repository.RespuestaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RespuestaService {
    @Autowired
    private RespuestaRepository respuestaRepository;

    public List<Respuesta> listarPorTopico(Long topicoId) {
        // Implementar si se requiere filtrar por tópico
        return respuestaRepository.findAll();
    }

    public Respuesta crear(Respuesta respuesta) {
        return respuestaRepository.save(respuesta);
    }
}
