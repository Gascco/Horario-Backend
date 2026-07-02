package com.example.Horario.Service;

import com.example.Horario.Entity.BloqueHorario;
import com.example.Horario.Repository.BloqueHorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BloqueHorarioService {

    @Autowired
    private BloqueHorarioRepository bloqueHorarioRepository;

    public List<BloqueHorario> listarTodas() {
        return bloqueHorarioRepository.findAll();
    }

    public Optional<BloqueHorario> buscarPorId(Long id) {
        return bloqueHorarioRepository.findById(id);
    }

    public BloqueHorario guardarBloqueHorario(BloqueHorario bloqueHorario) {
        return bloqueHorarioRepository.save(bloqueHorario);
    }

    public void eliminarBloqueHorario(Long id) {
        bloqueHorarioRepository.deleteById(id);
    }
}