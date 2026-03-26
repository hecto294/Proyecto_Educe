package com.educe.proyecto.service;
 
import com.educe.proyecto.entity.Horario;
import com.educe.proyecto.repository.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.Optional;
 
@Service
public class HorarioService {
 
    @Autowired
    private HorarioRepository horarioRepository;
 
    public List<Horario> listarTodos() {
        return horarioRepository.findAll();
    }
 
    public Optional<Horario> buscarPorId(Integer id) {
        return horarioRepository.findById(id);
    }
 
    public Horario guardar(Horario horario) {
        return horarioRepository.save(horario);
    }
 
    public Horario actualizar(Integer id, Horario horarioActualizado) {
        return horarioRepository.findById(id).map(horario -> {
            horario.setFecha(horarioActualizado.getFecha());
            horario.setHora(horarioActualizado.getHora());
            horario.setJornada(horarioActualizado.getJornada());
            horario.setFichaIdficha(horarioActualizado.getFichaIdficha());
            return horarioRepository.save(horario);
        }).orElseThrow(() -> new RuntimeException("Horario no encontrado con id: " + id));
    }
 
    public void eliminar(Integer id) {
        horarioRepository.deleteById(id);
    }
}