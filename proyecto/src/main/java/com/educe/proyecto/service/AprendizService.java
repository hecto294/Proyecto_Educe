package com.educe.proyecto.service;

import com.educe.proyecto.entity.Aprendiz;
import com.educe.proyecto.repository.AprendizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AprendizService {

    private final AprendizRepository repo;

    // Constructor
    public AprendizService(AprendizRepository repo) {
        this.repo = repo;
    }

    // Guardar aprendiz
    public Aprendiz guardar(Aprendiz a) {
        return repo.save(a);
    }

    // Listar todos
    public List<Aprendiz> listarTodos() {
        return repo.findAll();
    }

    // Buscar por ID
    public Aprendiz buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Buscar por nombre
    public List<Aprendiz> buscarPorNombre(String nombre) {
        return repo.findByNombre(nombre);
    }

    // Eliminar por ID
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}