package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Competencias;
import com.educe.proyecto.service.CompetenciasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/competencias")
public class CompetenciasController {

    @Autowired
    private CompetenciasService competenciasService;

    @PostMapping("/ficha/{idFicha}")
    public ResponseEntity<Competencias> guardarCompetencia(
            @RequestBody Competencias competencia,
            @PathVariable Integer idFicha) {
        Competencias guardada = competenciasService.guardarCompetencia(competencia, idFicha);
        return ResponseEntity.ok(guardada);
    }

    @GetMapping
    public ResponseEntity<List<Competencias>> listarTodas() {
        List<Competencias> competencias = competenciasService.listarTodasCompetencias();
        return ResponseEntity.ok(competencias);
    }

    @GetMapping("/ficha/{idFicha}")
    public ResponseEntity<List<Competencias>> listarPorFicha(@PathVariable Integer idFicha) {
        List<Competencias> competencias = competenciasService.listarCompetenciasPorFicha(idFicha);
        return ResponseEntity.ok(competencias);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCompetencia(@PathVariable Integer id) {
        competenciasService.eliminarCompetencia(id);
        return ResponseEntity.noContent().build();
    }
}