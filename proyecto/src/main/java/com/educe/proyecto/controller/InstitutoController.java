package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Instituto;
import com.educe.proyecto.service.InstitutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/institutos")
@Tag(name = "Institutos", description = "Gestión de institutos educativos")
public class InstitutoController {

    private final InstitutoService service;

    // Constructor
    public InstitutoController(InstitutoService service) {
        this.service = service;
    }

    // Crear instituto
    @Operation(summary = "Registrar instituto")
    @PostMapping
    public Instituto crear(@RequestBody Instituto instituto) {
        return service.guardar(instituto);
    }

    // Listar todos
    @Operation(summary = "Listar institutos")
    @GetMapping
    public List<Instituto> listar() {
        return service.listarTodos();
    }

    // Buscar por localización
    @Operation(summary = "Buscar por localización")
    @GetMapping("/localizacion/{loc}")
    public List<Instituto> porLocalizacion(@PathVariable String loc) {
        return service.buscarPorLocalizacion(loc);
    }

    // Eliminar instituto
    @Operation(summary = "Eliminar instituto")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Instituto eliminado";
    }
}