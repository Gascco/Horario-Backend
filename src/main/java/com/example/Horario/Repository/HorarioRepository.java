package com.example.Horario.Repository;

import com.example.Horario.Entity.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Long> {
    boolean existsBySeccion_IdSeccionAndEstado(Long idSeccion, String estado);
}