package com.example.Horario.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "carga_academica")
public class CargaAcademica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCarga;

    @ManyToOne
    @JoinColumn(name = "id_docente", nullable = false)
    @JsonIgnoreProperties({"usuario"})
    private Docente docente;

    @ManyToOne
    @JoinColumn(name = "id_curso", nullable = false)
    private Curso curso;

    @ManyToOne
    @JoinColumn(name = "id_seccion", nullable = false)
    @JsonIgnoreProperties({"tutor"}) // Evita bucle si la sección tiene tutor (que es un docente)
    private Seccion seccion;

    @Column(name = "cantidad_bloques_semanales", nullable = false)
    private Integer cantidadBloquesSemanales;

    @Column(name = "bloques_maximos_por_dia", nullable = false)
    private Integer bloquesMaximosPorDia;

    public CargaAcademica() {}

    public Long getIdCarga() {
        return idCarga;
    }
    public void setIdCarga(Long idCarga) {
        this.idCarga = idCarga;
    }

    public Docente getDocente() {
        return docente;
    }
    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public Curso getCurso() {
        return curso;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Seccion getSeccion() {
        return seccion;
    }
    public void setSeccion(Seccion seccion) {
        this.seccion = seccion;
    }

    public Integer getCantidadBloquesSemanales() {
        return cantidadBloquesSemanales;
    }
    public void setCantidadBloquesSemanales(Integer cantidadBloquesSemanales) {
        this.cantidadBloquesSemanales = cantidadBloquesSemanales;
    }

    public Integer getBloquesMaximosPorDia() {
        return bloquesMaximosPorDia;
    }
    public void setBloquesMaximosPorDia(Integer bloquesMaximosPorDia) {
        this.bloquesMaximosPorDia = bloquesMaximosPorDia;
    }
}