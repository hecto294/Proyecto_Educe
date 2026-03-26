package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instructor")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInstructor;

    private String nombre;
    private Integer edad;
    private String nroDocumento;

    // Constructor vacío (obligatorio para JPA)
    public Instructor() {}

    // Constructor con datos
    public Instructor(String nombre, Integer edad, String nroDocumento) {
        this.nombre = nombre;
        this.edad = edad;
        this.nroDocumento = nroDocumento;
    }

    // Getters y Setters
    public Long getIdInstructor() { return idInstructor; }
    public void setIdInstructor(Long id) { this.idInstructor = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getNroDocumento() { return nroDocumento; }
    public void setNroDocumento(String nro) { this.nroDocumento = nro; }
}