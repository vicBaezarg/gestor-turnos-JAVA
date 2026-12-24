package gestor_turnos.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import gestor_turnos.model.Profesional;
import gestor_turnos.repository.ProfesionalRepository;

@Service 
public class ProfesionalService {
    private final ProfesionalRepository profesionalRepository;

    public ProfesionalService(ProfesionalRepository profesionalRepository) {
        this.profesionalRepository = profesionalRepository;
    }

    public List<Profesional> listarTodos() {
        return profesionalRepository.findAll();
    }

    public Optional<Profesional> buscarPorId(Long id) {
        return profesionalRepository.findById(id);
    }

    public Profesional guardar(Profesional profesional) {
        return profesionalRepository.save(profesional);
    }

    public void eliminar(Long id) {
        profesionalRepository.deleteById(id);
    }
}
