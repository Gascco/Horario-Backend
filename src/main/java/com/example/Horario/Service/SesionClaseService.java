package com.example.Horario.Service;

import com.example.Horario.Entity.SesionClase;
import com.example.Horario.Repository.SesionClaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}