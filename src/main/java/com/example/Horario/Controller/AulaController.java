package com.example.Horario.Controller;

import com.example.Horario.Entity.Aula;
import com.example.Horario.Service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/aulas")
@CrossOrigin(origins = "*")
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @GetMapping
    public List<Aula> listarAulas() {
        return aulaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aula> obtenerAulaPorId(@PathVariable Long id) {
        Optional<Aula> aula = aulaService.buscarPorId(id);
        return aula.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Aula> crearAula(@RequestBody Aula aula) {
        Aula nuevaAula = aulaService.guardarAula(aula);
        return ResponseEntity.ok(nuevaAula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aula> actualizarAula(@PathVariable Long id, @RequestBody Aula aulaActualizada) {
        Optional<Aula> aulaExistente = aulaService.buscarPorId(id);

        if (aulaExistente.isPresent()) {
            Aula aula = aulaExistente.get();
            aula.setNombreNumero(aulaActualizada.getNombreNumero());
            aula.setCapacidadAlumnos(aulaActualizada.getCapacidadAlumnos());
            aula.setTipoAula(aulaActualizada.getTipoAula());

            Aula guardada = aulaService.guardarAula(aula);
            return ResponseEntity.ok(guardada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAula(@PathVariable Long id) {
        if (aulaService.buscarPorId(id).isPresent()) {
            aulaService.eliminarAula(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}