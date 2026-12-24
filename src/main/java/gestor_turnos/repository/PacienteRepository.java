package gestor_turnos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gestor_turnos.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}