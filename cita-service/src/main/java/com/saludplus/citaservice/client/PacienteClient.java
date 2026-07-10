package com.saludplus.citaservice.client;

import com.saludplus.citaservice.dto.PacienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Solo usamos el "name", Eureka se encarga de buscar la IP y el puerto real
@FeignClient(name = "paciente-service")
public interface PacienteClient {

    @GetMapping("/api/v1/pacientes/{id}")
    PacienteDTO getPacienteById(@PathVariable("id") Long id);
}