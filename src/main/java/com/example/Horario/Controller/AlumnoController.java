package com.example.Horario.Controller;

import com.example.Horario.Entity.Alumno;
import com.example.Horario.Service.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin(origins = "*")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    @GetMapping
    public List<Alumno> listarAlumnos() {
        return alumnoService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alumno> obtenerAlumnoPorId(@PathVariable Long id) {
        Optional<Alumno> alumno = alumnoService.buscarPorId(id);
        return alumno.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Alumno> crearAlumno(@RequestBody Alumno alumno) {
        Alumno nuevoAlumno = alumnoService.guardarAlumno(alumno);
        return ResponseEntity.ok(nuevoAlumno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alumno> actualizarAlumno(@PathVariable Long id, @RequestBody Alumno alumnoActualizado) {
        Optional<Alumno> alumnoExistente = alumnoService.buscarPorId(id);

        if (alumnoExistente.isPresent()) {
            Alumno alumno = alumnoExistente.get();
            alumno.setUsuario(alumnoActualizado.getUsuario());
            alumno.setSeccion(alumnoActualizado.getSeccion());
            alumno.setNombreCompleto(alumnoActualizado.getNombreCompleto());
            alumno.setCodigoEstudiante(alumnoActualizado.getCodigoEstudiante());

            Alumno guardado = alumnoService.guardarAlumno(alumno);
            return ResponseEntity.ok(guardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlumno(@PathVariable Long id) {
        if (alumnoService.buscarPorId(id).isPresent()) {
            alumnoService.eliminarAlumno(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}