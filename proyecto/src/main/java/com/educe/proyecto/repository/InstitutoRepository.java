package com.educe.proyecto.repository;

import com.educe.proyecto.entity.Instituto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstitutoRepository extends JpaRepository<Instituto, Long> {

    List<Instituto> findByLocalizacion(String localizacion);

}