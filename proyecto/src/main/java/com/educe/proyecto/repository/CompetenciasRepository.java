package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Competencias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompetenciasRepository extends JpaRepository<Competencias, Integer> {
    List<Competencias> findByFichaIdficha(Integer idFicha);
}