package com.naruto.system.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.naruto.system.domain.AsignacionMision;
import com.naruto.system.dto.MisionDTO;
import com.naruto.system.dto.NinjaDTO;
import com.naruto.system.repository.AsignacionMisionRepository;

@Service
public class ReporteService {

    @Autowired
    private AsignacionMisionRepository asignacionRepository;

    @Autowired
    private RestTemplate restTemplate;

    // Leemos las URLs del docker-compose environment
    @Value("${NINJA_SERVICE_URL:http://ninja-service:8080}")
    private String ninjaServiceUrl;

    @Value("${MISION_SERVICE_URL:http://mision-service:8080}")
    private String misionServiceUrl;

    public String generarReporteTxt() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE OFICIAL DE ALDEA (MICROSERVICIOS) ===\n\n");

        try {
            // 1. Traer datos de los otros microservicios
            NinjaDTO[] ninjasArray = restTemplate.getForObject(ninjaServiceUrl + "/api/ninjas", NinjaDTO[].class);
            MisionDTO[] misionesArray = restTemplate.getForObject(misionServiceUrl + "/api/misiones", MisionDTO[].class);
            
            List<NinjaDTO> ninjas = Arrays.asList(ninjasArray);
            List<MisionDTO> misiones = Arrays.asList(misionesArray);
            List<AsignacionMision> asignaciones = asignacionRepository.findAll();

            // Mapa rápido para buscar nombres por ID
            Map<Long, String> mapaNombresNinja = ninjas.stream()
                .collect(Collectors.toMap(NinjaDTO::getId, NinjaDTO::getNombre));

            // --- SECCIÓN NINJAS ---
            sb.append("--- NINJAS REGISTRADOS ---\n");
            for (NinjaDTO n : ninjas) {
                sb.append(String.format("- [%d] %s | Rango: %s\n", n.getId(), n.getNombre(), n.getRango()));
            }
            sb.append("\n");

            // --- SECCIÓN MISIONES Y EQUIPOS ---
            sb.append("--- MISIONES Y ASIGNACIONES ---\n");
            for (MisionDTO m : misiones) {
                sb.append(String.format("[MISION] %s (Rango %s) | Recompensa: %.0f\n", 
                    m.getTitulo(), m.getRango(), m.getRecompensa()));
                
                // Buscar asignaciones para esta misión
                List<AsignacionMision> equipo = asignaciones.stream()
                    .filter(a -> a.getMisionId().equals(m.getId()))
                    .toList();

                if (equipo.isEmpty()) {
                    sb.append("   >> Estado: Sin asignar.\n");
                } else {
                    sb.append("   >> EQUIPO ASIGNADO:\n");
                    for (AsignacionMision asig : equipo) {
                        String nombreNinja = mapaNombresNinja.getOrDefault(asig.getNinjaId(), "Ninja Desconocido");
                        String estado = asig.isCompletada() ? "(COMPLETADA)" : "(EN PROGRESO)";
                        sb.append(String.format("      - %s %s\n", nombreNinja, estado));
                    }
                }
                sb.append("\n");
            }

        } catch (Exception e) {
            sb.append("\n[ERROR] No se pudieron recuperar todos los datos.\n");
            sb.append("Causa: ").append(e.getMessage());
            e.printStackTrace();
        }

        return sb.toString();
    }
}