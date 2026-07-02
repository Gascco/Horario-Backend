package com.example.Horario.Service;

import com.example.Horario.Entity.Aula;
import com.example.Horario.Repository.AulaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AulaService {

    @Autowired
    private AulaRepository aulaRepository;

    public List<Aula> listarTodas() {
        return aulaRepository.findAll();
    }

    public Optional<Aula> buscarPorId(Long id) {
        return aulaRepository.findById(id);
    }

    public Aula guardarAula(Aula aula) {
        return aulaRepository.save(aula);
    }

    public void eliminarAula(Long id) {
        aulaRepository.deleteById(id);
    }
}