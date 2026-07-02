package com.example.Horario.Repository;

import com.example.Horario.Entity.CargaAcademica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CargaAcademicaRepository extends JpaRepository<CargaAcademica, Long> {}