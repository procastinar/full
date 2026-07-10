# Microservicio de Pacientes - Salud Plus

**Propósito:** Este microservicio es el encargado de gestionar las operaciones principales y de carga masiva para los pacientes del sistema médico. Permite interactuar con la base de datos para registrar, consultar, modificar y eliminar perfiles de pacientes.

## Rutas Principales de la API
* `GET /api/v1/pacientes` : Obtiene una lista con todos los pacientes registrados.
* `GET /api/v1/pacientes/{id}` : Busca y retorna un paciente específico según su identificador.
* `POST /api/v1/pacientes` : Registra un nuevo paciente en el sistema.
* `POST /api/v1/pacientes/masivo` : Permite la carga masiva de múltiples pacientes.
* `PUT /api/v1/pacientes/{id}` : Actualiza la información de un paciente existente.
* `DELETE /api/v1/pacientes/{id}` : Elimina el registro de un paciente.

## Documentación Interactiva (Swagger)
La especificación detallada de los endpoints, parámetros y códigos de respuesta se encuentra disponible levantando el servicio y accediendo a:
`http://localhost:8080/doc/swagger-ui/index.html`