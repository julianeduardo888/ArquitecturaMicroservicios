package com.naruto.system.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignacion_mision")
public class AsignacionMision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Guardamos solo los IDs para microservicios
    @Column(name = "ninja_id", nullable = false)
    private Long ninjaId;

    @Column(name = "mision_id", nullable = false)
    private Long misionId;

    @Column(nullable = false)
    private boolean completada = false;

    private LocalDate fechaAsignacion;
    private LocalDate fechaCompletacion;

    // Constructor vacío
    public AsignacionMision() {}

    // Constructor para crear nuevas asignaciones
    public AsignacionMision(Long ninjaId, Long misionId) {
        this.ninjaId = ninjaId;
        this.misionId = misionId;
        this.fechaAsignacion = LocalDate.now();
        this.completada = false;
    }

    // --- GETTERS Y SETTERS (Obligatorios para que Spring funcione) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getNinjaId() { return ninjaId; }
    public void setNinjaId(Long ninjaId) { this.ninjaId = ninjaId; }

    public Long getMisionId() { return misionId; }
    public void setMisionId(Long misionId) { this.misionId = misionId; }

    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) {
        this.completada = completada;
        if (completada) {
            this.fechaCompletacion = LocalDate.now();
        }
    }

    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }

    public LocalDate getFechaCompletacion() { return fechaCompletacion; }
    public void setFechaCompletacion(LocalDate fechaCompletacion) { this.fechaCompletacion = fechaCompletacion; }
}