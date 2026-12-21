package org.example.data.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Asignatura {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private int plazas;
    private int plazasLibres;

    // Tabla intermedia matriculas(alumno_id, asignatura_id) generada por Hibernate
    @ManyToMany
    @JoinTable(name = "matriculas",
            joinColumns = @JoinColumn(name = "asignatura_id"),
            inverseJoinColumns = @JoinColumn(name = "alumno_id"))
    private Set<Alumno> alumnos = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(Set<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }

    public int getPlazasLibres() {
        return plazasLibres;
    }

    public void setPlazasLibres() {
        this.plazasLibres = this.plazas-this.alumnos.size();
    }
}

