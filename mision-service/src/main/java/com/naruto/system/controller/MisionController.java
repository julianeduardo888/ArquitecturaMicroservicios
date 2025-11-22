package com.naruto.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.naruto.system.domain.Mision;
import com.naruto.system.service.MisionService;

@RestController
@RequestMapping("/api/misiones")
public class MisionController {

    @Autowired
    private MisionService misionService;

    @PostMapping
    public Mision registrarMision(@RequestBody MisionService.MisionDTO dto) {
        return misionService.registrarMision(dto);
    }

    @GetMapping
    public List<Mision> listarMisiones() {
        return misionService.listarMisiones();
    }
    
    @GetMapping("/{id}")
    public Mision obtenerMision(@PathVariable Long id) {
        return misionService.obtenerMision(id);
    }
}