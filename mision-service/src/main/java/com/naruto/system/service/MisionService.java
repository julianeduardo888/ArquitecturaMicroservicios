package com.naruto.system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naruto.system.domain.Mision;
import com.naruto.system.domain.Rango;
import com.naruto.system.domain.RangoMision;
import com.naruto.system.repository.MisionRepository;

@Service
public class MisionService {

    @Autowired
    private MisionRepository misionRepository;

    // DTO simple para recibir datos del controller
    public static record MisionDTO(String titulo, String descripcion, RangoMision rango, double recompensa, Rango rangoRequerido) {}

    // 1. Registrar Misión
    public Mision registrarMision(MisionDTO dto) {
        Mision mision = new Mision(dto.titulo(), dto.descripcion(), dto.rango(), dto.recompensa(), dto.rangoRequerido());
        return misionRepository.save(mision);
    }

    // 2. Listar todas las misiones (SIN ninjas, solo datos de misión)
    public List<Mision> listarMisiones() {
        return misionRepository.findAll();
    }

    // 3. Buscar una misión por ID
    public Mision obtenerMision(Long id) {
        return misionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Misión no encontrada"));
    }
}