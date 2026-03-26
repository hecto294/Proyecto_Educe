package com.educe.proyecto.service;

import com.educe.proyecto.entity.Ficha;
import com.educe.proyecto.repository.FichaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FichaService {

    @Autowired
    private FichaRepository fichaRepository;

    public List<Ficha> listarTodos() {
        return fichaRepository.findAll();
    }

    public Optional<Ficha> buscarPorId(Integer id) {
        return fichaRepository.findById(id);
    }

    public List<Ficha> buscarPorPrograma(String programa) {
        return fichaRepository.findByPrograma(programa);
    }

    public List<Ficha> buscarPorModalidad(String modalidad) {
        return fichaRepository.findByModalidad(modalidad);
    }

    public Ficha guardar(Ficha ficha) {
        return fichaRepository.save(ficha);
    }

    public Ficha actualizar(Integer id, Ficha fichaActualizada) {
        return fichaRepository.findById(id).map(ficha -> {
            ficha.setCantidadAprendiz(fichaActualizada.getCantidadAprendiz());
            ficha.setPrograma(fichaActualizada.getPrograma());
            ficha.setFormacion(fichaActualizada.getFormacion());
            ficha.setModalidad(fichaActualizada.getModalidad());
            return fichaRepository.save(ficha);
        }).orElseThrow(() -> new RuntimeException("Ficha no encontrada con id: " + id));
    }

    public void eliminar(Integer id) {
        fichaRepository.deleteById(id);
    }
}