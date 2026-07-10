package com.SaludPlus.pacienteservice.controller;

import com.SaludPlus.pacienteservice.model.Paciente;
import com.SaludPlus.pacienteservice.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/pacientes")
@Tag(name = "Pacientes", description = "Operaciones relacionadas con la gestión médica de los pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    // GET: http://localhost:8080/api/v1/pacientes
    @GetMapping
    @Operation(summary = "Obtener todos los pacientes", description = "Obtiene una lista completa de todos los pacientes registrados en la base de datos")
    public ResponseEntity<List<Paciente>> listarTodos() {
        List<Paciente> pacientes = service.obtenerTodos();
        if (pacientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pacientes);
    }

    // GET: http://localhost:8080/api/v1/pacientes/{id}
    @GetMapping("/{id}")
    @Operation(summary = "Obtener un paciente por ID", description = "Busca y retorna los detalles de un paciente específico utilizando su identificador único")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente encontrado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    public ResponseEntity<Paciente> obtenerPorId(
            @Parameter(description = "ID del paciente a buscar", required = true)
            @PathVariable Long id) {
        Optional<Paciente> paciente = service.obtenerPorId(id);
        if (paciente.isPresent()) {
            return ResponseEntity.ok(paciente.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST: http://localhost:8080/api/v1/pacientes
    @PostMapping
    @Operation(summary = "Crear un nuevo paciente", description = "Registra un nuevo paciente en la base de datos del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Paciente creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos enviados en la petición")
    })
    public ResponseEntity<Paciente> crearPaciente(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Objeto Paciente con los datos a registrar", required = true)
            @RequestBody Paciente paciente) {
        Paciente nuevoPaciente = service.registrarPaciente(paciente);
        return new ResponseEntity<>(nuevoPaciente, HttpStatus.CREATED);
    }

    // PUT: http://localhost:8080/api/v1/pacientes/{id}
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un paciente", description = "Actualiza los datos de un paciente existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    public ResponseEntity<Paciente> actualizarPaciente(
            @Parameter(description = "ID del paciente a actualizar", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Objeto Paciente con los datos actualizados", required = true)
            @RequestBody Paciente paciente) {
        Optional<Paciente> pacienteExistente = service.obtenerPorId(id);
        if (pacienteExistente.isPresent()) {
            Paciente pac = pacienteExistente.get();
            pac.setRut(paciente.getRut());
            pac.setNombre(paciente.getNombre());
            pac.setApellido(paciente.getApellido());
            pac.setEdad(paciente.getEdad());
            return ResponseEntity.ok(service.registrarPaciente(pac));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE: http://localhost:8080/api/v1/pacientes/{id}
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un paciente", description = "Elimina el registro de un paciente del sistema mediante su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Paciente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    public ResponseEntity<Void> eliminarPaciente(
            @Parameter(description = "ID del paciente a eliminar", required = true)
            @PathVariable Long id) {
        try {
            service.eliminarPaciente(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST: http://localhost:8080/api/v1/pacientes/masivo
    @PostMapping("/masivo")
    @Operation(summary = "Carga masiva de pacientes", description = "Permite registrar múltiples pacientes en una sola petición")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pacientes registrados exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error en el formato de la lista enviada")
    })
    public ResponseEntity<List<Paciente>> crearPacientesMasivo(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Lista de pacientes a registrar", required = true)
            @RequestBody List<Paciente> pacientes) {
        List<Paciente> nuevosPacientes = service.guardarMasivo(pacientes);
        return new ResponseEntity<>(nuevosPacientes, HttpStatus.CREATED);
    }
}