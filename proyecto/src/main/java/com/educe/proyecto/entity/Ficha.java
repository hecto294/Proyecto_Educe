package com.educe.proyecto.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "ficha")
public class Ficha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idficha")
    private Integer idficha;

    @Column(name = "cantidad_aprendiz", nullable = false)
    private Integer cantidadAprendiz;

    @Column(name = "programa", nullable = false, length = 45)
    private String programa;

    @Column(name = "formacion", nullable = false, length = 45)
    private String formacion;

    @Column(name = "modalidad", nullable = false, length = 45)
    private String modalidad;

    @OneToMany(mappedBy = "ficha", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Competencias> competencias;

    // Getters y setters
    public Integer getIdficha() { return idficha; }
    public void setIdficha(Integer idficha) { this.idficha = idficha; }
    public Integer getCantidadAprendiz() { return cantidadAprendiz; }
    public void setCantidadAprendiz(Integer cantidadAprendiz) { this.cantidadAprendiz = cantidadAprendiz; }
    public String getPrograma() { return programa; }
    public void setPrograma(String programa) { this.programa = programa; }
    public String getFormacion() { return formacion; }
    public void setFormacion(String formacion) { this.formacion = formacion; }
    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }
    public List<Competencias> getCompetencias() { return competencias; }
    public void setCompetencias(List<Competencias> competencias) { this.competencias = competencias; }
}