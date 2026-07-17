package com.example.Horario.Controller;

import com.example.Horario.Entity.*;
import com.example.Horario.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.Horario.DTO.SwapRequest;
import com.example.Horario.Service.HorarioService;
import com.example.Horario.Service.SesionClaseService;
import java.util.Collections;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioRepository horarioRepository;

    @Autowired
    private SesionClaseRepository sesionClaseRepository;

    @Autowired
    private CargaAcademicaRepository cargaAcademicaRepository;

    @Autowired
    private AulaRepository aulaRepository;

    @Autowired
    private BloqueHorarioRepository bloqueHorarioRepository;

    @Autowired
    private HorarioService horarioService;

    @Autowired
    private SesionClaseService sesionClaseService;

    @Autowired
    private SeccionRepository seccionRepository;

    @PostMapping("/guardar_propuesta")
    public ResponseEntity<?> guardarPropuestaGenerada(@RequestBody Map<String, Object> propuestaSeleccionada) {
        try {
            if (!propuestaSeleccionada.containsKey("idSeccion") || propuestaSeleccionada.get("idSeccion") == null) {
                return ResponseEntity.badRequest().body("{\"error\": \"idSeccion es obligatorio\"}");
            }

            Long idSeccion = Long.parseLong(propuestaSeleccionada.get("idSeccion").toString());
            Seccion seccion = seccionRepository.findById(idSeccion)
                    .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

            Horario nuevoHorario = new Horario();
            nuevoHorario.setEstado("ACTIVO");
            nuevoHorario.setPeriodoAcademico("2026-I");
            nuevoHorario.setFechaGeneracion(LocalDateTime.now());
            nuevoHorario.setVersion("1");
            nuevoHorario.setSeccion(seccion);

            Horario horarioGuardado = horarioRepository.save(nuevoHorario);

            List<Map<String, Object>> matriz = (List<Map<String, Object>>) propuestaSeleccionada.get("matriz");
            if (matriz != null) {
                for (Map<String, Object> claseMap : matriz) {
                    SesionClase sesion = new SesionClase();
                    sesion.setHorario(horarioGuardado);
                    sesion.setDiaSemana(claseMap.get("dia").toString());

                    Long idCarga = Long.parseLong(claseMap.get("idCarga").toString());
                    Long idAula = Long.parseLong(claseMap.get("idAula").toString());
                    Long idBloque = Long.parseLong(claseMap.get("bloque").toString());

                    CargaAcademica carga = cargaAcademicaRepository.findById(idCarga)
                            .orElseThrow(() -> new RuntimeException("Carga no encontrada: " + idCarga));
                    Aula aula = aulaRepository.findById(idAula)
                            .orElseThrow(() -> new RuntimeException("Aula no encontrada: " + idAula));
                    BloqueHorario bloque = bloqueHorarioRepository.findById(idBloque)
                            .orElseThrow(() -> new RuntimeException("Bloque no encontrado: " + idBloque));

                    sesion.setCargaAcademica(carga);
                    sesion.setAula(aula);
                    sesion.setBloqueHorario(bloque);

                    sesionClaseRepository.save(sesion);
                }
            }

            return ResponseEntity.ok().body("{\"mensaje\": \"Horario y sesiones guardadas exitosamente\"}");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"Error al guardar: " + e.getMessage() + "\"}");
        }
    }

    @GetMapping
    public ResponseEntity<List<Horario>> listarTodos() {
        return ResponseEntity.ok(horarioRepository.findAll());
    }

    @GetMapping("/{idHorario}/sesiones")
    public ResponseEntity<List<SesionClase>> obtenerSesionesPorHorario(@PathVariable Long idHorario) {
        return ResponseEntity.ok(sesionClaseRepository.findByHorario_IdHorario(idHorario));
    }

    @PutMapping("/{id}/baja")
    public ResponseEntity<?> darDeBaja(@PathVariable Long id) {
        horarioService.darDeBaja(id);
        return ResponseEntity.ok(Collections.singletonMap("mensaje", "Horario dado de baja exitosamente"));
    }

    @PostMapping("/{id}/intercambiar")
    public ResponseEntity<?> intercambiarSesiones(@PathVariable Long id, @RequestBody SwapRequest request) {
        try {
            sesionClaseService.intercambiarSesiones(request.getIdSesion1(), request.getIdSesion2());
            return ResponseEntity.ok(Collections.singletonMap("mensaje", "Clases intercambiadas con éxito"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", e.getMessage()));
        }
    }
}