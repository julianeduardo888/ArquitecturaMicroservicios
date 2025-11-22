package com.naruto.system.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MisionDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String rango;
    private double recompensa;
    private String rangoRequerido;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getRango() { return rango; }
    public void setRango(String rango) { this.rango = rango; }
    public double getRecompensa() { return recompensa; }
    public void setRecompensa(double recompensa) { this.recompensa = recompensa; }
    public String getRangoRequerido() { return rangoRequerido; }
    public void setRangoRequerido(String rangoRequerido) { this.rangoRequerido = rangoRequerido; }
}