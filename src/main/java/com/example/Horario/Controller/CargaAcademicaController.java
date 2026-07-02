package com.example.Horario.Controller;

import com.example.Horario.Entity.CargaAcademica;
import com.example.Horario.Service.CargaAcademicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cargas")
@CrossOrigin(origins = "*")
public class CargaAcademicaController {

    @Autowired
    private CargaAcademicaService cargaAcademicaService;

    @GetMapping
    public List<CargaAcademica> listarCargas() {
        return cargaAcademicaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CargaAcademica> obtenerCargaPorId(@PathVariable Long id) {
        Optional<CargaAcademica> carga = cargaAcademicaService.buscarPorId(id);
        return carga.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CargaAcademica> crearCarga(@RequestBody CargaAcademica cargaAcademica) {
        CargaAcademica nuevaCarga = cargaAcademicaService.guardarCargaAcademica(cargaAcademica);
        return ResponseEntity.ok(nuevaCarga);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CargaAcademica> actualizarCarga(@PathVariable Long id, @RequestBody CargaAcademica cargaActualizada) {
        Optional<CargaAcademica> cargaExistente = cargaAcademicaService.buscarPorId(id);

        if (cargaExistente.isPresent()) {
            CargaAcademica carga = cargaExistente.get();
            carga.setDocente(cargaActualizada.getDocente());
            carga.setCurso(cargaActualizada.getCurso());
            carga.setSeccion(cargaActualizada.getSeccion());
            carga.setCantidadBloquesSemanales(cargaActualizada.getCantidadBloquesSemanales());
            carga.setBloquesMaximosPorDia(cargaActualizada.getBloquesMaximosPorDia());

            CargaAcademica guardada = cargaAcademicaService.guardarCargaAcademica(carga);
            return ResponseEntity.ok(guardada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCarga(@PathVariable Long id) {
        if (cargaAcademicaService.buscarPorId(id).isPresent()) {
            cargaAcademicaService.eliminarCargaAcademica(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}