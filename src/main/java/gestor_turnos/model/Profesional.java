package gestor_turnos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table (name = "profesionales")
public class Profesional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                                            
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column (nullable = false)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Column (nullable = false)
    private String apellido;

    @NotBlank(message = "La especialidad es obligatoria")
    @Column (nullable = false)
    private String especialidad;

    @NotBlank(message = "La matrícula es obligatoria")
    @Column (nullable = false, unique = true)
    private String matricula;

    //Hibernate crea un objeto vacio y lo va llenando con atributos
    public Profesional() {
    }

    //constructor con parametros
    public Profesional(String nombre, String apellido, String especialidad, String matricula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Long getId() {
    return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
    

    