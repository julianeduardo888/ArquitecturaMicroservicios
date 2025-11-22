package com.naruto.system.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.naruto.system.domain.AsignacionMision;
import com.naruto.system.repository.AsignacionMisionRepository;

@Service
public class AsignacionService {

    @Autowired
    private AsignacionMisionRepository repository;

    // --- ¡ESTA ES LA LÍNEA QUE TE FALTA! ---
    // Debe ser 'public' para que el Controller la pueda ver
    public static record AsignacionEquipoDTO(Long misionId, List<Long> ninjaIds) {} 
    // ---------------------------------------

    public List<AsignacionMision> asignarEquipo(AsignacionEquipoDTO dto) {
        List<AsignacionMision> guardadas = new ArrayList<>();
        
        // Lógica de negocio
        for (Long ninjaId : dto.ninjaIds()) {
            AsignacionMision nueva = new AsignacionMision(ninjaId, dto.misionId());
            guardadas.add(repository.save(nueva));
        }
        return guardadas;
    }
}