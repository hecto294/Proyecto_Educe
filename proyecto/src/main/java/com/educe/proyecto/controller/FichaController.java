package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Ficha;
import com.educe.proyecto.service.FichaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fichas")
public class FichaController {

    @Autowired
    private FichaService fichaService;

    @GetMapping
    public ResponseEntity<List<Ficha>> listarTodas() {
        return ResponseEntity.ok(fichaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ficha> buscarPorId(@PathVariable Integer id) {
        return fichaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Ficha> guardar(@RequestBody Ficha ficha) {
        return ResponseEntity.ok(fichaService.guardar(ficha));
    }
}