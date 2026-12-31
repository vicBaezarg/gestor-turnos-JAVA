package gestor_turnos.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestor_turnos.model.Profesional;
import gestor_turnos.service.ProfesionalService;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalController {
    private final ProfesionalService profesionalService;

    public ProfesionalController(ProfesionalService profesionalService) {
        this.profesionalService = profesionalService;
    }

    @GetMapping
    public List<Profesional> listarProfesionales() {
        return profesionalService.listarTodos();
    }
    
    @GetMapping("/{id}")
    public Optional<Profesional> obtenerProfesionalPorId(@PathVariable Long id) {
        return profesionalService.buscarPorId(id);
    }

    @PostMapping
    public Profesional crearProfesional(@Valid @RequestBody Profesional profesional) {
        return profesionalService.guardar(profesional);
    }

    @DeleteMapping("/{id}")
    public void eliminarProfesional(@PathVariable Long id) {
        profesionalService.eliminar(id);
    }
}
