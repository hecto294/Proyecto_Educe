package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

    List<Aprendiz> findByNombre(String nombre);

    Optional<Aprendiz> findByEmail(String email);

    boolean existsByEmail(String email);

}