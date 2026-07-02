package com.example.Horario.Controller;

import com.example.Horario.Entity.Administrador;
import com.example.Horario.Service.AdministradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/administradores")
@CrossOrigin(origins = "*")
public class AdministradorController {

    @Autowired
    private AdministradorService administradorService;

    @GetMapping
    public List<Administrador> listarAdministradores() {
        return administradorService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrador> obtenerAdministradorPorId(@PathVariable Long id) {
        Optional<Administrador> administrador = administradorService.buscarPorId(id);
        return administrador.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Administrador> crearAdministrador(@RequestBody Administrador administrador) {
        Administrador nuevoAdministrador = administradorService.guardarAdministrador(administrador);
        return ResponseEntity.ok(nuevoAdministrador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrador> actualizarAdministrador(@PathVariable Long id, @RequestBody Administrador administradorActualizado) {
        Optional<Administrador> administradorExistente = administradorService.buscarPorId(id);

        if (administradorExistente.isPresent()) {
            Administrador administrador = administradorExistente.get();
            administrador.setUsuario(administradorActualizado.getUsuario());
            administrador.setNombreCompleto(administradorActualizado.getNombreCompleto());
            administrador.setCargo(administradorActualizado.getCargo());

            Administrador guardado = administradorService.guardarAdministrador(administrador);
            return ResponseEntity.ok(guardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAdministrador(@PathVariable Long id) {
        if (administradorService.buscarPorId(id).isPresent()) {
            administradorService.eliminarAdministrador(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}