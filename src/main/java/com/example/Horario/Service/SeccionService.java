package com.example.Horario.Service;

import com.example.Horario.Entity.Seccion;
import com.example.Horario.Repository.SeccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SeccionService {
    @Autowired private SeccionRepository repo;

    public List<Seccion> listarTodas() {
        return repo.findAll();
    }
    public Optional<Seccion> buscarPorId(Long id) {
        return repo.findById(id);
    }
    public Seccion guardar(Seccion s) {
        return repo.save(s);
    }
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}