package com.naruto.system.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos extra que no necesitemos
public class NinjaDTO {
    private Long id;
    private String nombre;
    private String rango;
    // No necesitamos stats ni aldea completa para el reporte simple, solo el nombre
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRango() { return rango; }
    public void setRango(String rango) { this.rango = rango; }
}