package com.example.Horario.Config;

import com.example.Horario.Entity.Aula;
import com.example.Horario.Entity.BloqueHorario;
import com.example.Horario.Entity.Usuario;
import com.example.Horario.Repository.AulaRepository;
import com.example.Horario.Repository.BloqueHorarioRepository;
import com.example.Horario.Repository.CursoRepository;
import com.example.Horario.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AulaRepository aulaRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private BloqueHorarioRepository bloqueHorarioRepository;


    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario();
            admin.setEmail("admin@ceibos.edu.pe");
            admin.setPassword(passwordEncoder.encode("1234"));
            admin.setRol("ROLE_ADMIN");
            admin.setEstado(true);
            usuarioRepository.save(admin);
            System.out.println("Administrador de prueba cargado.");
        }

        if (aulaRepository.count() == 0) {
            Aula a = new Aula();
            a.setNombreNumero("Aula 101");
            a.setCapacidadAlumnos(30);
            a.setTipoAula("CLASE");
            aulaRepository.save(a);
        }
        if (bloqueHorarioRepository.count() == 0) {
            BloqueHorario b1 = new BloqueHorario();
            b1.setHoraInicio(LocalTime.of(7, 25));
            b1.setHoraFin(LocalTime.of(8, 10));
            b1.setTipoBloque("CLASE");
            bloqueHorarioRepository.save(b1);
        }
        System.out.println("Datos de prueba base cargados.");

    }

}