package com.example.Horario.Controller;

import com.example.Horario.Entity.Aula;
import com.example.Horario.Entity.BloqueHorario;
import com.example.Horario.Entity.CargaAcademica;
import com.example.Horario.Service.AulaService;
import com.example.Horario.Service.BloqueHorarioService;
import com.example.Horario.Service.CargaAcademicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/generador")
@CrossOrigin(origins = "*")
public class GeneradorController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CargaAcademicaService cargaAcademicaService;

    @Autowired
    private BloqueHorarioService bloqueHorarioService;

    @Autowired
    private AulaService aulaService;

    private final String PYTHON_API_URL = "http://localhost:5000/generar-horario";

    @PostMapping("/iniciar/{idSeccion}")
    public ResponseEntity<?> generarHorarioAutomatico(@PathVariable Long idSeccion) {
        try {

            List<CargaAcademica> cargasDeLaSeccion = cargaAcademicaService.listarTodas().stream()
                    .filter(c -> c.getSeccion() != null && c.getSeccion().getIdSeccion().equals(idSeccion))
                    .collect(Collectors.toList());

            List<BloqueHorario> bloques = bloqueHorarioService.listarTodas();
            List<Aula> aulas = aulaService.listarTodas();

            Map<String, Object> payloadParaPython = new HashMap<>();
            payloadParaPython.put("cargasAcademicas", cargasDeLaSeccion);
            payloadParaPython.put("bloquesHorarios", bloques);
            payloadParaPython.put("aulas", aulas);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(payloadParaPython, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(PYTHON_API_URL, request, Map.class);

            return ResponseEntity.ok(response.getBody());

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al comunicarse con el motor de Python: " + e.getMessage());
        }
    }
}