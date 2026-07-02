package com.example.Horario.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "aula")
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAula;

    @Column(name = "nombre_numero", nullable = false, length = 50)
    private String nombreNumero;

    @Column(name = "capacidad_alumnos", nullable = false)
    private Integer capacidadAlumnos;

    @Column(name = "tipo_aula", nullable = false, length = 50)
    private String tipoAula;

    public Aula() {}

    public Long getIdAula() {
        return idAula;
    }
    public void setIdAula(Long idAula) {
        this.idAula = idAula;
    }

    public String getNombreNumero() {
        return nombreNumero;
    }
    public void setNombreNumero(String nombreNumero) {
        this.nombreNumero = nombreNumero;
    }

    public Integer getCapacidadAlumnos() {
        return capacidadAlumnos;
    }
    public void setCapacidadAlumnos(Integer capacidadAlumnos) {
        this.capacidadAlumnos = capacidadAlumnos;
    }

    public String getTipoAula() {
        return tipoAula;
    }
    public void setTipoAula(String tipoAula) {
        this.tipoAula = tipoAula;
    }
}