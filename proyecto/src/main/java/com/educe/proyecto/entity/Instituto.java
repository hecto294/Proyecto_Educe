package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instituto")
public class Instituto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInstituto;

    private String nombre;
    private String localizacion;
    private String horario;

    // Constructor vacío
    public Instituto() {
    }

    // Constructor con parámetros
    public Instituto(String nombre, String localizacion, String horario) {
        this.nombre = nombre;
        this.localizacion = localizacion;
        this.horario = horario;
    }

    // Getters y Setters
    public Long getIdInstituto() {
        return idInstituto;
    }

    public void setIdInstituto(Long idInstituto) {
        this.idInstituto = idInstituto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
}