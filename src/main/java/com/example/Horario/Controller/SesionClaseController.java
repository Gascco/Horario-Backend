package com.example.Horario.Controller;

import com.example.Horario.Entity.SesionClase;
import com.example.Horario.Service.SesionClaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sesiones")
@CrossOrigin(origins = "*")
public class SesionClaseController {

    @Autowired
    private SesionClaseService sesionClaseService;

    @GetMapping
    public List<SesionClase> listarSesiones() {
        return sesionClaseService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SesionClase> obtenerSesionPorId(@PathVariable Long id) {
        Optional<SesionClase> sesion = sesionClaseService.buscarPorId(id);
        return sesion.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SesionClase> crearSesion(@RequestBody SesionClase sesionClase) {
        SesionClase nuevaSesion = sesionClaseService.guardarSesionClase(sesionClase);
        return ResponseEntity.ok(nuevaSesion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SesionClase> actualizarSesion(@PathVariable Long id, @RequestBody SesionClase sesionActualizada) {
        Optional<SesionClase> sesionExistente = sesionClaseService.buscarPorId(id);

        if (sesionExistente.isPresent()) {
            SesionClase sesion = sesionExistente.get();
            sesion.setHorario(sesionActualizada.getHorario());
            sesion.setCargaAcademica(sesionActualizada.getCargaAcademica());
            sesion.setAula(sesionActualizada.getAula());
            sesion.setDiaSemana(sesionActualizada.getDiaSemana());
            sesion.setBloqueHorario(sesionActualizada.getBloqueHorario());

            SesionClase guardada = sesionClaseService.guardarSesionClase(sesion);
            return ResponseEntity.ok(guardada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSesion(@PathVariable Long id) {
        if (sesionClaseService.buscarPorId(id).isPresent()) {
            sesionClaseService.eliminarSesionClase(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}