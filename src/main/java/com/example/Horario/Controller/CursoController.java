package com.example.Horario.Controller;

import com.example.Horario.Entity.Curso;
import com.example.Horario.Service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/cursos") @CrossOrigin(origins = "*")
public class CursoController {
    @Autowired private CursoService service;

    @GetMapping public List<Curso> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtener(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping public ResponseEntity<Curso> crear(@RequestBody Curso c) {
        return ResponseEntity.ok(service.guardar(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if(service.buscarPorId(id).isPresent()) {
            service.eliminar(id); return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}