package com.example.Horario.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class VerificadorPython {

    @Autowired
    private RestTemplate restTemplate;

    private final String PYTHON_PING_URL = "http://localhost:5000/ping";

    @EventListener(ApplicationReadyEvent.class)
    public void verificarConexion() {
        System.out.println("\n==========================================================");
        System.out.println("Buscando conexión con el motor de generacion...");

        try {
            restTemplate.getForObject(PYTHON_PING_URL, String.class);
            System.out.println("ÉXITO: El motor de Python está conectado");
        } catch (Exception e) {
            System.out.println("ADVERTENCIA : No se detecta el motor de Python.");
        }
        System.out.println("==========================================================\n");
    }
}