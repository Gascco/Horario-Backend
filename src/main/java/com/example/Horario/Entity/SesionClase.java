package com.example.Horario.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "sesion_clase")
public class SesionClase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSesion;

    @ManyToOne
    @JoinColumn(name = "id_horario", nullable = false)
    @JsonIgnoreProperties({"sesiones"})
    private Horario horario;

    @ManyToOne
    @JoinColumn(name = "id_carga", nullable = false)
    private CargaAcademica cargaAcademica;

    @ManyToOne
    @JoinColumn(name = "id_aula", nullable = false)
    private Aula aula;

    @Column(name = "dia_semana", nullable = false, length = 20)
    private String diaSemana;

    @ManyToOne
    @JoinColumn(name = "id_bloque", nullable = false)
    private BloqueHorario bloqueHorario;

    public SesionClase() {}

    public Long getIdSesion() {
        return idSesion;
    }
    public void setIdSesion(Long idSesion) {
        this.idSesion = idSesion;
    }

    public Horario getHorario() {
        return horario;
    }
    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    public CargaAcademica getCargaAcademica() {
        return cargaAcademica;
    }
    public void setCargaAcademica(CargaAcademica cargaAcademica) {
        this.cargaAcademica = cargaAcademica;
    }

    public Aula getAula() {
        return aula;
    }
    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public String getDiaSemana() {
        return diaSemana;
    }
    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public BloqueHorario getBloqueHorario() {
        return bloqueHorario;
    }
    public void setBloqueHorario(BloqueHorario bloqueHorario) {
        this.bloqueHorario = bloqueHorario;
    }
}