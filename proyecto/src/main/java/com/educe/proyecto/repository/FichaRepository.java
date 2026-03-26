package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FichaRepository extends JpaRepository<Ficha, Integer> {
    List<Ficha> findByPrograma(String programa);
    List<Ficha> findByModalidad(String modalidad);
}