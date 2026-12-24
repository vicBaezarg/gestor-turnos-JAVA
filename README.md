Gestor de Turnos Médicos (API REST)
API REST desarrollada con Java 21 y Spring Boot para la gestión de pacientes, profesionales y turnos médicos. El proyecto está estructurado bajo una arquitectura en capas (model, repository, service, controller) con persistencia en base de datos en memoria H2.

Tecnologías
Java 21

Spring Boot (Spring Web, Spring Data JPA)

Hibernate

H2 Database (en memoria)

Maven

Arquitectura del proyecto
src/main/java/gestor_turnos/

controller/   Endpoints REST (Paciente, Profesional, Turno)

service/      Lógica de negocio y validaciones

repository/   Interfaces Spring Data JPA

model/        Entidades y enum EstadoTurno

Cómo ejecutarlo localmente
Cloná el repositorio:
git clone https://github.com/vicbaezarg/gestor-turnos-JAVA.git
cd gestor-turnos-JAVA

Levantá el servidor con Maven:
./mvnw spring-boot:run

La API queda disponible en http://localhost:8080

(Al usar H2 en memoria, los datos se reinician cada vez que se apaga el servidor).

Endpoints principales
Pacientes (/api/pacientes)

GET    /api/pacientes        Listar todos los pacientes

GET    /api/pacientes/{id}   Obtener un paciente por ID

POST   /api/pacientes        Crear un paciente

DELETE /api/pacientes/{id}   Eliminar un paciente

Profesionales (/api/profesionales)

GET    /api/profesionales        Listar todos los profesionales

GET    /api/profesionales/{id}   Obtener un profesional por ID

POST   /api/profesionales        Crear un profesional

DELETE /api/profesionales/{id}   Eliminar un profesional

Turnos (/api/turnos)

GET    /api/turnos              Listar todos los turnos

GET    /api/turnos/{id}         Obtener un turno por ID

POST   /api/turnos              Crear un turno (asigna estado PENDIENTE por defecto)

PATCH  /api/turnos/{id}/estado  Actualizar el estado de un turno

DELETE /api/turnos/{id}         Eliminar un turno

Ejemplos de uso (POST y PATCH de turnos)
Crear un turno (POST /api/turnos):
{
"fechaHoraInicio": "2026-12-28T10:00:00",
"fechaHoraFin": "2026-12-28T10:30:00",
"paciente": { "id": 1 },
"profesional": { "id": 1 }
}

Cambiar el estado (PATCH /api/turnos/1/estado):
"CONFIRMADO"

(Valores posibles: PENDIENTE, CONFIRMADO, CANCELADO — enviar como string JSON entre comillas).

Autor
Victoria Báez — https://github.com/vicbaezarg
