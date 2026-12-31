package gestor_turnos.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestor_turnos.model.EstadoTurno;
import gestor_turnos.model.Turnos;
import gestor_turnos.service.TurnoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/turnos")
public class TurnoController {
    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService) {
        this.turnoService = turnoService;
    }

    @GetMapping
    public List<Turnos> listarTurnos() {
        return turnoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Turnos> obtenerTurnoPorId(@PathVariable Long id) {
        return turnoService.buscarPorId(id);
    }

    @PostMapping
    public Turnos crearTurno(@Valid @RequestBody Turnos turno) {
        return turnoService.guardar(turno);
    }

    @DeleteMapping("/{id}")
    public void eliminarTurno(@PathVariable Long id) {
        turnoService.eliminar(id);
    }

    @PatchMapping("/{id}/estado")
    public Optional<Turnos> actualizarEstadoTurno(@PathVariable Long id, @RequestBody EstadoTurno nuevoEstado) {
        return turnoService.actualizarEstado(id, nuevoEstado);
    }
}