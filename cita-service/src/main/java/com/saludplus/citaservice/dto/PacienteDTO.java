package com.saludplus.citaservice.dto;

import lombok.Data;

@Data
public class PacienteDTO {
    private Long id;
    private String nombre;
    // Si tu paciente tiene apellido o RUT que quieras mostrar en la cita, agrégalo aquí.
}