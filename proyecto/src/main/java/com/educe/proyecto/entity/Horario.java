package com.educe.proyecto.entity;
 
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
 
@Entity
@Table(name = "horario")
public class Horario {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idhorario")
    private Integer idhorario;
 
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
 
    @Column(name = "hora", nullable = false)
    private LocalTime hora;
 
    @Column(name = "jornada", nullable = false, length = 45)
    private String jornada;
 
    @Column(name = "ficha_idficha", nullable = false)
    private Integer fichaIdficha;
 
    public Integer getIdhorario() { return idhorario; }
    public void setIdhorario(Integer idhorario) { this.idhorario = idhorario; }
 
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
 
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
 
    public String getJornada() { return jornada; }
    public void setJornada(String jornada) { this.jornada = jornada; }
 
    public Integer getFichaIdficha() { return fichaIdficha; }
    public void setFichaIdficha(Integer fichaIdficha) { this.fichaIdficha = fichaIdficha; }
}