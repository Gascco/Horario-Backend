package com.example.Horario.Controller;

import com.example.Horario.Entity.Horario;
import com.example.Horario.Service.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @GetMapping
    public List<Horario> listarHorarios() {
        return horarioService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Horario> obtenerHorarioPorId(@PathVariable Long id) {
        Optional<Horario> horario = horarioService.buscarPorId(id);
        return horario.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Horario> crearHorario(@RequestBody Horario horario) {
        Horario nuevoHorario = horarioService.guardarHorario(horario);
        return ResponseEntity.ok(nuevoHorario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Horario> actualizarHorario(@PathVariable Long id, @RequestBody Horario horarioActualizado) {
        Optional<Horario> horarioExistente = horarioService.buscarPorId(id);

        if (horarioExistente.isPresent()) {
            Horario horario = horarioExistente.get();
            horario.setPeriodoAcademico(horarioActualizado.getPeriodoAcademico());
            horario.setVersion(horarioActualizado.getVersion());
            horario.setEstado(horarioActualizado.getEstado());
            horario.setFechaGeneracion(horarioActualizado.getFechaGeneracion());

            Horario guardado = horarioService.guardarHorario(horario);
            return ResponseEntity.ok(guardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHorario(@PathVariable Long id) {
        if (horarioService.buscarPorId(id).isPresent()) {
            horarioService.eliminarHorario(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}