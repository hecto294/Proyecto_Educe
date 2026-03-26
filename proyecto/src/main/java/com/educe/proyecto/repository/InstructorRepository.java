package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    // Buscar instructor por nombre
    List<Instructor> findByNombre(String nombre);

    // Buscar instructor por número de documento
 Instructor findByNroDocumento(String nroDocumento);
}