package com.example.Horario.Entity;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "bloque_horario")
public class BloqueHorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBloque;

    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    @Column(name = "tipo_bloque", nullable = false, length = 50)
    private String tipoBloque;

    public BloqueHorario() {}

    public Long getIdBloque() {
        return idBloque;
    }
    public void setIdBloque(Long idBloque) {
        this.idBloque = idBloque;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }
    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public String getTipoBloque() {
        return tipoBloque;
    }
    public void setTipoBloque(String tipoBloque) {
        this.tipoBloque = tipoBloque;
    }
}