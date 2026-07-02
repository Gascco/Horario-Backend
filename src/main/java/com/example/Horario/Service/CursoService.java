package com.example.Horario.Service;

import com.example.Horario.Entity.Curso;
import com.example.Horario.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoService {
    @Autowired private CursoRepository repo;

    public List<Curso> listarTodos() {
        return repo.findAll();
    }
    public Optional<Curso> buscarPorId(Long id) {
        return repo.findById(id);
    }
    public Curso guardar(Curso c) {
        return repo.save(c);
    }
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}