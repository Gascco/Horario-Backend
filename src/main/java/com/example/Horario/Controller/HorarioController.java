package com.example.Horario.Controller;

import com.example.Horario.Entity.*;
import com.example.Horario.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/guardar_propuesta")
    public ResponseEntity<?> guardarPropuestaGenerada(@RequestBody Map<String, Object> propuestaSeleccionada) {
        try {
            Horario nuevoHorario = new Horario();
            nuevoHorario.setEstado("ACTIVO");
            nuevoHorario.setPeriodoAcademico("2026-I");
            nuevoHorario.setFechaGeneracion(LocalDateTime.now());
            nuevoHorario.setVersion("1");

            Horario horarioGuardado = horarioRepository.save(nuevoHorario);

            List<Map<String, Object>> matriz = (List<Map<String, Object>>) propuestaSeleccionada.get("matriz");

            for (Map<String, Object> claseMap : matriz) {
                SesionClase sesion = new SesionClase();

                sesion.setHorario(horarioGuardado);

                sesion.setDiaSemana(claseMap.get("dia").toString());

                Long idCarga = Long.parseLong(claseMap.get("idCarga").toString());
                Long idAula = Long.parseLong(claseMap.get("idAula").toString());
                Long idBloque = Long.parseLong(claseMap.get("bloque").toString());

                CargaAcademica carga = cargaAcademicaRepository.findById(idCarga).orElse(null);
                Aula aula = aulaRepository.findById(idAula).orElse(null);
                BloqueHorario bloque = bloqueHorarioRepository.findById(idBloque).orElse(null);

                sesion.setCargaAcademica(carga);
                sesion.setAula(aula);
                sesion.setBloqueHorario(bloque);

                sesionClaseRepository.save(sesion);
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
}