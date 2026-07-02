package com.example.Horario.Service;

import com.example.Horario.Entity.CargaAcademica;
import com.example.Horario.Repository.CargaAcademicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CargaAcademicaService {

    @Autowired
    private CargaAcademicaRepository cargaAcademicaRepository;

    public List<CargaAcademica> listarTodas() {
        return cargaAcademicaRepository.findAll();
    }

    public Optional<CargaAcademica> buscarPorId(Long id) {
        return cargaAcademicaRepository.findById(id);
    }

    public CargaAcademica guardarCargaAcademica(CargaAcademica cargaAcademica) {
        return cargaAcademicaRepository.save(cargaAcademica);
    }

    public void eliminarCargaAcademica(Long id) {
        cargaAcademicaRepository.deleteById(id);
    }
}