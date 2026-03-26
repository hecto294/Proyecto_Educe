package com.educe.proyecto.service;

import com.educe.proyecto.entity.Competencias;
import com.educe.proyecto.repository.CompetenciasRepository;
import com.educe.proyecto.repository.FichaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetenciasService {

    @Autowired
    private CompetenciasRepository competenciasRepository;

    @Autowired
    private FichaRepository fichaRepository;

    public Competencias guardarCompetencia(Competencias competencia, Integer idFicha) {
        var ficha = fichaRepository.findById(idFicha)
                .orElseThrow(() -> new RuntimeException("Ficha no encontrada con id: " + idFicha));
        competencia.setFicha(ficha);
        return competenciasRepository.save(competencia);
    }

    public List<Competencias> listarTodasCompetencias() {
        return competenciasRepository.findAll();
    }

    public List<Competencias> listarCompetenciasPorFicha(Integer idFicha) {
        return competenciasRepository.findByFichaIdficha(idFicha);
    }

    public void eliminarCompetencia(Integer id) {
        competenciasRepository.deleteById(id);
    }
}