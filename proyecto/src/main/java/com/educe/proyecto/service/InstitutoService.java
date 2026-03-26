package com.educe.proyecto.service;

import com.educe.proyecto.entity.Instituto;
import com.educe.proyecto.repository.InstitutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstitutoService {

    private final InstitutoRepository repo;

    // Constructor
    public InstitutoService(InstitutoRepository repo) {
        this.repo = repo;
    }

    // Guardar instituto
    public Instituto guardar(Instituto i) {
        return repo.save(i);
    }

    // Listar todos los institutos
    public List<Instituto> listarTodos() {
        return repo.findAll();
    }

    // Buscar por ID
    public Instituto buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Buscar por localización
    public List<Instituto> buscarPorLocalizacion(String loc) {
        return repo.findByLocalizacion(loc);
    }

    // Eliminar por ID
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}