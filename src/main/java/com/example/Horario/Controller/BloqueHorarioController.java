package com.example.Horario.Controller;

import com.example.Horario.Entity.BloqueHorario;
import com.example.Horario.Service.BloqueHorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bloques")
@CrossOrigin(origins = "*")
public class BloqueHorarioController {

    @Autowired
    private BloqueHorarioService bloqueHorarioService;

    @GetMapping
    public List<BloqueHorario> listarBloques() {
        return bloqueHorarioService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BloqueHorario> obtenerBloquePorId(@PathVariable Long id) {
        Optional<BloqueHorario> bloque = bloqueHorarioService.buscarPorId(id);
        return bloque.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BloqueHorario> crearBloque(@RequestBody BloqueHorario bloqueHorario) {
        BloqueHorario nuevoBloque = bloqueHorarioService.guardarBloqueHorario(bloqueHorario);
        return ResponseEntity.ok(nuevoBloque);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BloqueHorario> actualizarBloque(@PathVariable Long id, @RequestBody BloqueHorario bloqueActualizado) {
        Optional<BloqueHorario> bloqueExistente = bloqueHorarioService.buscarPorId(id);

        if (bloqueExistente.isPresent()) {
            BloqueHorario bloque = bloqueExistente.get();
            bloque.setHoraInicio(bloqueActualizado.getHoraInicio());
            bloque.setHoraFin(bloqueActualizado.getHoraFin());
            bloque.setTipoBloque(bloqueActualizado.getTipoBloque());

            BloqueHorario guardado = bloqueHorarioService.guardarBloqueHorario(bloque);
            return ResponseEntity.ok(guardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarBloque(@PathVariable Long id) {
        if (bloqueHorarioService.buscarPorId(id).isPresent()) {
            bloqueHorarioService.eliminarBloqueHorario(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}