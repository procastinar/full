package com.SaludPlus.pacienteservice.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private String rut;
    private String nombreCompleto;
    private String email;
    private String telefono;
}