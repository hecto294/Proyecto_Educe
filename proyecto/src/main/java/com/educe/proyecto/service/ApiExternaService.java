package com.educe.proyecto.service;
 
import com.educe.proyecto.dto.ExternalUserDTO;      // UN SOLO import correcto
import com.educe.proyecto.entity.Aprendiz;
import com.educe.proyecto.repository.AprendizRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
 
import java.util.List;
 
@Service
public class ApiExternaService {
 
    private final WebClient webClient;
    private final AprendizRepository aprendizRepository;
 
    public ApiExternaService(WebClient.Builder builder,
                             AprendizRepository aprendizRepository) {
        this.webClient = builder
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
        this.aprendizRepository = aprendizRepository;
    }
 
    // Consumir API y retornar datos sin guardar
    public List<ExternalUserDTO> consultarUsuariosExternos() {
        return webClient.get()
                .uri("/users")
                .retrieve()
                .bodyToFlux(ExternalUserDTO.class)
                .collectList()
                .block();
    }
 
    // Consumir API y guardar en tabla aprendices
    public String importarComoAprendices() {
        List<ExternalUserDTO> usuarios = consultarUsuariosExternos();
        for (ExternalUserDTO dto : usuarios) {
            if (!aprendizRepository.existsByEmail(dto.getEmail())) {
                Aprendiz a = new Aprendiz();
                a.setNombre(dto.getName());
                a.setEmail(dto.getEmail());
                a.setEdad(18);
                aprendizRepository.save(a);
            }
        }
        return "Importacion completada: " + usuarios.size() + " usuarios procesados";
    }
}