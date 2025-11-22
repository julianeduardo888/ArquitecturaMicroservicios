package com.naruto.system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.naruto.system.domain.AsignacionMision;
import com.naruto.system.service.AsignacionService;

@RestController
@RequestMapping("/api/asignar")
public class AsignacionController {

    @Autowired
    private AsignacionService asignacionService;

    // Endpoint: POST /api/asignar/equipo
    @PostMapping("/equipo")
    public List<AsignacionMision> asignarEquipo(@RequestBody AsignacionService.AsignacionEquipoDTO dto) {
        return asignacionService.asignarEquipo(dto);
    }
}