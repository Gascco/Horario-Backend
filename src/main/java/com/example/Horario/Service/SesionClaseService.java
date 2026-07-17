package com.example.Horario.Service;

import com.example.Horario.Entity.Aula;
import com.example.Horario.Entity.BloqueHorario;
import com.example.Horario.Entity.SesionClase;
import com.example.Horario.Repository.SesionClaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SesionClaseService {

    @Autowired
    private SesionClaseRepository sesionClaseRepository;

    public List<SesionClase> listarTodas() {
        return sesionClaseRepository.findAll();
    }

    public Optional<SesionClase> buscarPorId(Long id) {
        return sesionClaseRepository.findById(id);
    }

    public SesionClase guardarSesionClase(SesionClase sesionClase) {
        return sesionClaseRepository.save(sesionClase);
    }

    public void eliminarSesionClase(Long id) {
        sesionClaseRepository.deleteById(id);
    }

    @Transactional
    public void intercambiarSesiones(Long idSesion1, Long idSesion2) {
        SesionClase s1 = sesionClaseRepository.findById(idSesion1).orElseThrow();
        SesionClase s2 = sesionClaseRepository.findById(idSesion2).orElseThrow();

        if (!s1.getHorario().getIdHorario().equals(s2.getHorario().getIdHorario())) {
            throw new RuntimeException("Las sesiones no pertenecen al mismo horario");
        }

        List<SesionClase> todasLasSesiones = sesionClaseRepository.findAll();

        Long idDocente1 = s1.getCargaAcademica().getDocente().getIdDocente();
        Long idDocente2 = s2.getCargaAcademica().getDocente().getIdDocente();

        for (SesionClase sc : todasLasSesiones) {
            if (sc.getHorario().getIdHorario().equals(s1.getHorario().getIdHorario()) &&
                    !sc.getIdSesion().equals(s1.getIdSesion()) &&
                    !sc.getIdSesion().equals(s2.getIdSesion())) {

                if (sc.getCargaAcademica().getDocente().getIdDocente().equals(idDocente1) &&
                        sc.getDiaSemana().equals(s2.getDiaSemana()) &&
                        sc.getBloqueHorario().getIdBloque().equals(s2.getBloqueHorario().getIdBloque())) {
                    throw new RuntimeException("Cruce detectado: El profesor " + sc.getCargaAcademica().getDocente().getNombreCompleto() + " ya tiene clases en ese horario.");
                }

                if (sc.getCargaAcademica().getDocente().getIdDocente().equals(idDocente2) &&
                        sc.getDiaSemana().equals(s1.getDiaSemana()) &&
                        sc.getBloqueHorario().getIdBloque().equals(s1.getBloqueHorario().getIdBloque())) {
                    throw new RuntimeException("Cruce detectado: El profesor " + sc.getCargaAcademica().getDocente().getNombreCompleto() + " ya tiene clases en ese horario.");
                }
            }
        }

        String tempDia = s1.getDiaSemana();
        BloqueHorario tempBloque = s1.getBloqueHorario();
        Aula tempAula = s1.getAula();

        s1.setDiaSemana(s2.getDiaSemana());
        s1.setBloqueHorario(s2.getBloqueHorario());
        s1.setAula(s2.getAula());

        s2.setDiaSemana(tempDia);
        s2.setBloqueHorario(tempBloque);
        s2.setAula(tempAula);

        sesionClaseRepository.save(s1);
        sesionClaseRepository.save(s2);
    }
}