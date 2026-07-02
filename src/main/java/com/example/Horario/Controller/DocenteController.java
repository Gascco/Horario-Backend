package com.example.Horario.Controller;

import com.example.Horario.Entity.Docente;
import com.example.Horario.Service.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/docentes")
@CrossOrigin(origins = "*")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @GetMapping
    public List<Docente> listarDocentes() {
        return docenteService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> obtenerDocentePorId(@PathVariable Long id) {
        Optional<Docente> docente = docenteService.buscarPorId(id);
        return docente.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Docente> crearDocente(@RequestBody Docente docente) {
        Docente nuevoDocente = docenteService.guardarDocente(docente);
        return ResponseEntity.ok(nuevoDocente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizarDocente(@PathVariable Long id, @RequestBody Docente docenteActualizado) {
        Optional<Docente> docenteExistente = docenteService.buscarPorId(id);

        if (docenteExistente.isPresent()) {
            Docente docente = docenteExistente.get();
            docente.setUsuario(docenteActualizado.getUsuario());
            docente.setNombreCompleto(docenteActualizado.getNombreCompleto());
            docente.setEspecialidad(docenteActualizado.getEspecialidad());
            docente.setTipoJornada(docenteActualizado.getTipoJornada());

            Docente guardado = docenteService.guardarDocente(docente);
            return ResponseEntity.ok(guardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long id) {
        if (docenteService.buscarPorId(id).isPresent()) {
            docenteService.eliminarDocente(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}