package com.educe.proyecto.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "competencias")
public class Competencias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_competencias")
    private Integer idCompetencias;

    @Column(name = "materia", nullable = false, length = 45)
    private String materia;

    @Column(name = "descripcion", length = 100)
    private String descripcion;

    @Column(name = "cupo_maximo")
    private Integer cupoMaximo;

    @Column(name = "ambiente", nullable = false, length = 45)
    private String ambiente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ficha_idficha", referencedColumnName = "idficha", nullable = false)
    private Ficha ficha;

    // Getters y setters
    public Integer getIdCompetencias() { return idCompetencias; }
    public void setIdCompetencias(Integer idCompetencias) { this.idCompetencias = idCompetencias; }
    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Integer getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(Integer cupoMaximo) { this.cupoMaximo = cupoMaximo; }
    public String getAmbiente() { return ambiente; }
    public void setAmbiente(String ambiente) { this.ambiente = ambiente; }
    public Ficha getFicha() { return ficha; }
    public void setFicha(Ficha ficha) { this.ficha = ficha; }
}