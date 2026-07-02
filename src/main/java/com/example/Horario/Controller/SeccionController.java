package com.example.Horario.Controller;

import com.example.Horario.Entity.Seccion;
import com.example.Horario.Service.SeccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/secciones") @CrossOrigin(origins = "*")
public class SeccionController {
    @Autowired private SeccionService service;

    @GetMapping public List<Seccion> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seccion> obtener(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping public ResponseEntity<Seccion> crear(@RequestBody Seccion s) {
        return ResponseEntity.ok(service.guardar(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if(service.buscarPorId(id).isPresent()) {
            service.eliminar(id); return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}