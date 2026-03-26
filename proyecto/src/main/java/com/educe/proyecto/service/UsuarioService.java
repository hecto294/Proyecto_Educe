package com.educe.proyecto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.educe.proyecto.model.Usuario;
import com.educe.proyecto.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository repository;

    public List<Usuario> listar(){
        return repository.findAll();
    }

    public Usuario guardar(Usuario usuario){
        return repository.save(usuario);
    }

}