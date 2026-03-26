package com.educe.proyecto.repository;
 
import com.educe.proyecto.entity.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface HorarioRepository extends JpaRepository<Horario, Integer> {
}