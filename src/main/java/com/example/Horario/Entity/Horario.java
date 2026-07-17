package com.example.Horario.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "horario")
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHorario;

    @Column(name = "periodo_academico", nullable = false, length = 50)
    private String periodoAcademico;

    @Column(nullable = false, length = 50)
    private String version;

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;

    @ManyToOne
    @JoinColumn(name = "id_seccion")
    private Seccion seccion;

    public Horario() {
        this.fechaGeneracion = LocalDateTime.now();
    }

    public Long getIdHorario() {
        return idHorario;
    }
    public void setIdHorario(Long idHorario) {
        this.idHorario = idHorario;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }
    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public String getVersion() { return version; }
    public void setVersion(String version) {
        this.version = version;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public Seccion getSeccion() {
        return seccion;
    }
    public void setSeccion(Seccion seccion) {
        this.seccion = seccion;
    }
}