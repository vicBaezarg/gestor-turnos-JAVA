package gestor_turnos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gestor_turnos.model.Turnos;

public interface TurnoRepository extends JpaRepository<Turnos, Long> {
}