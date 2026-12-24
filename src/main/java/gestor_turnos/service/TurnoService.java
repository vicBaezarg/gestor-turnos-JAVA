package gestor_turnos.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import gestor_turnos.model.EstadoTurno;
import gestor_turnos.model.Turnos;
import gestor_turnos.repository.TurnoRepository;

@Service
public class TurnoService {
    private final TurnoRepository turnoRepository;

    public TurnoService(TurnoRepository turnoRepository) {
        this.turnoRepository = turnoRepository;
    }

    public List<Turnos> listarTodos() {
        return turnoRepository.findAll();
    }

    public Optional<Turnos> buscarPorId(Long id) {
        return turnoRepository.findById(id);
    }

    public void eliminar(Long id) {
        turnoRepository.deleteById(id);
    }

    public Turnos guardar(Turnos turno) {
        if (turno.getFechaHoraFin().isBefore(turno.getFechaHoraInicio()) || turno.getFechaHoraFin().isEqual(turno.getFechaHoraInicio())) {
            throw new IllegalArgumentException("La fecha y hora de fin no puede ser anterior a la fecha y hora de inicio.");
        }
        if (turno.getEstado() == null) {
            turno.setEstado(EstadoTurno.PENDIENTE);
        }
        return turnoRepository.save(turno);
    }

    public Optional<Turnos> actualizarEstado(Long id, EstadoTurno nuevoEstado) {
        Optional<Turnos> turnoOptional = turnoRepository.findById(id);
        if (turnoOptional.isPresent()) {
            Turnos turno = turnoOptional.get();
            turno.setEstado(nuevoEstado);
            turnoRepository.save(turno);
            return Optional.of(turno);
        }
        return Optional.empty();
    }
}
