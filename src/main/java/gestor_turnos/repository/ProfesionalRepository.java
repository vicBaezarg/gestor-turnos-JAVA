package gestor_turnos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gestor_turnos.model.Profesional;

public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {
}