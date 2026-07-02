package com.example.Horario.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCurso;

    @Column(name = "nombre_curso", nullable = false, length = 150)
    private String nombreCurso;

    @Column(name = "grado_correspondiente", nullable = false, length = 50)
    private String gradoCorrespondiente;

    public Curso() {}

    public Long getIdCurso() {
        return idCurso;
    }
    public void setIdCurso(Long idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }
    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getGradoCorrespondiente() {
        return gradoCorrespondiente;
    }
    public void setGradoCorrespondiente(String gradoCorrespondiente) {
        this.gradoCorrespondiente = gradoCorrespondiente;
    }
}