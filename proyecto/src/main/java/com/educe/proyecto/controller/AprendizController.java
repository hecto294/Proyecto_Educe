package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Aprendiz;
import com.educe.proyecto.service.AprendizService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aprendices")
@Tag(name = "Aprendices", description = "Gestión de estudiantes del instituto")
public class AprendizController {

    private final AprendizService service;

    // Constructor
    public AprendizController(AprendizService service) {
        this.service = service;
    }

    // Crear aprendiz
    @Operation(summary = "Registrar aprendiz")
    @PostMapping
    public Aprendiz crear(@RequestBody Aprendiz aprendiz) {
        return service.guardar(aprendiz);
    }

    // Listar todos
    @Operation(summary = "Listar todos los aprendices")
    @GetMapping
    public List<Aprendiz> listar() {
        return service.listarTodos();
    }

    // Buscar por ID
    @Operation(summary = "Buscar aprendiz por ID")
    @GetMapping("/{id}")
    public Aprendiz buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Buscar por nombre
    @Operation(summary = "Buscar aprendices por nombre")
    @GetMapping("/nombre/{nombre}")
    public List<Aprendiz> buscarPorNombre(@PathVariable String nombre) {
        return service.buscarPorNombre(nombre);
    }

    // Eliminar aprendiz
    @Operation(summary = "Eliminar aprendiz")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Aprendiz eliminado correctamente";
    }
}