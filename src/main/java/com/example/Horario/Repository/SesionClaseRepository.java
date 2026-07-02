package com.example.Horario.Repository;

import com.example.Horario.Entity.SesionClase;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SesionClaseRepository extends JpaRepository<SesionClase, Long> {

    @EntityGraph(attributePaths = {"cargaAcademica", "cargaAcademica.docente", "cargaAcademica.curso", "aula", "bloqueHorario"})
    List<SesionClase> findByHorario_IdHorario(Long idHorario);

}