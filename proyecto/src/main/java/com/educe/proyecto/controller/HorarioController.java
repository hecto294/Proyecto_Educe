package com.educe.proyecto.controller;
 
import com.educe.proyecto.entity.Horario;
import com.educe.proyecto.service.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/horarios")
public class HorarioController {
 
    @Autowired
    private HorarioService horarioService;
 
    // GET /api/horarios — listar todos
    @GetMapping
    public List<Horario> listar() {
        return horarioService.listarTodos();
    }
 
    // GET /api/horarios/{id} — buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Horario> buscarPorId(@PathVariable Integer id) {
        return horarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // POST /api/horarios — crear nuevo
    @PostMapping
    public Horario crear(@RequestBody Horario horario) {
        return horarioService.guardar(horario);
    }
 
    // PUT /api/horarios/{id} — actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Horario> actualizar(@PathVariable Integer id,
        @RequestBody Horario horario) {
        try {
            return ResponseEntity.ok(horarioService.actualizar(id, horario));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
 
    // DELETE /api/horarios/{id} — eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        horarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}