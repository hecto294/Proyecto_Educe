package com.educe.proyecto.controller;

import com.educe.proyecto.entity.Instructor;
import com.educe.proyecto.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instructores")
@Tag(name = "Instructores", description = "Gestión de instructores del instituto")
public class InstructorController {

    private final InstructorService service;

    public InstructorController(InstructorService service) {
        this.service = service;
    }

    @Operation(summary = "Crear instructor", description = "Registra un nuevo instructor en el sistema")
    @PostMapping
    public Instructor crear(@RequestBody Instructor instructor) {
        return service.guardar(instructor);
    }

    @Operation(summary = "Listar instructores", description = "Retorna todos los instructores registrados")
    @GetMapping
    public List<Instructor> listar() { return service.listarTodos(); }

    @Operation(summary = "Buscar por ID", description = "Retorna un instructor según su ID")
    @GetMapping("/{id}")
    public Instructor buscarPorId(@PathVariable Long id) { return service.buscarPorId(id); }

    @Operation(summary = "Eliminar instructor", description = "Elimina un instructor por su ID")
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Instructor eliminado correctamente";
    }
}