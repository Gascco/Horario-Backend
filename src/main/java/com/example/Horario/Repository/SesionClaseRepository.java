package com.example.Horario.Repository;

import com.example.Horario.Entity.SesionClase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SesionClaseRepository extends JpaRepository<SesionClase, Long> {}