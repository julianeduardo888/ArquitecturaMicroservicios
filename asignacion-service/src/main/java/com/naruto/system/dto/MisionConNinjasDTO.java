package com.naruto.system.dto; // OJO: Ajusta esto según la carpeta donde esté el archivo

import java.util.List;

import com.naruto.system.domain.Rango;       // Asegúrate de tener el Enum copiado en este proyecto
import com.naruto.system.domain.RangoMision; // Asegúrate de tener el Enum copiado en este proyecto

public class MisionConNinjasDTO {
    private Long id;
    private String titulo;
    private RangoMision rango;
    private double recompensa;
    private Rango rangoRequerido;
    
    // Usamos el DTO de ninja, NO la entidad Ninja
    private List<NinjaResumenDTO> ninjasElegibles; 

    public MisionConNinjasDTO() {}

    // CAMBIO IMPORTANTE: El constructor ya NO recibe una "Mision", recibe los datos sueltos.
    public MisionConNinjasDTO(Long id, String titulo, RangoMision rango, double recompensa, Rango rangoRequerido) {
        this.id = id;
        this.titulo = titulo;
        this.rango = rango;
        this.recompensa = recompensa;
        this.rangoRequerido = rangoRequerido;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public RangoMision getRango() { return rango; }
    public double getRecompensa() { return recompensa; }
    public Rango getRangoRequerido() { return rangoRequerido; }
    public List<NinjaResumenDTO> getNinjasElegibles() { return ninjasElegibles; }
    
    public void setNinjasElegibles(List<NinjaResumenDTO> ninjasElegibles) {
        this.ninjasElegibles = ninjasElegibles;
    }
}