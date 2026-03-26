package com.educe.proyecto.controller;
 
import com.educe.proyecto.dto.ExternalUserDTO;
import com.educe.proyecto.service.ApiExternaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/externa")
public class ApiExternaController {
 
    private final ApiExternaService apiExternaService;
 
    public ApiExternaController(ApiExternaService apiExternaService) {
        this.apiExternaService = apiExternaService;
    }
 
    // GET /api/externa/usuarios — consultar sin guardar
    @GetMapping("/usuarios")
    public ResponseEntity<List<ExternalUserDTO>> consultarUsuarios() {
        List<ExternalUserDTO> usuarios = apiExternaService.consultarUsuariosExternos();
        return ResponseEntity.ok(usuarios);
    }
 
    // POST /api/externa/importar — importar y guardar en BD
    @PostMapping("/importar")
    public ResponseEntity<String> importar() {
        String resultado = apiExternaService.importarComoAprendices();
        return ResponseEntity.ok(resultado);
    }
}