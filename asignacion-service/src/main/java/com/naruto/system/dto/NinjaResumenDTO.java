package com.naruto.system.dto;

import com.naruto.system.domain.Rango; // Asegúrate de haber copiado el Enum Rango aquí

public record NinjaResumenDTO(
    Long id,
    String nombre,
    Rango rango
) {
    // Eliminamos el constructor que recibía (Ninja ninja)
}