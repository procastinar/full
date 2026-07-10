package com.saludplus.citaservice.service;

import com.saludplus.citaservice.client.MedicoClient;
import com.saludplus.citaservice.client.PacienteClient;
import com.saludplus.citaservice.dto.MedicoDTO;
import com.saludplus.citaservice.dto.PacienteDTO;
import com.saludplus.citaservice.model.Cita;
import com.saludplus.citaservice.repository.CitaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;
    private final PacienteClient pacienteClient;
    private final MedicoClient medicoClient;

    public Cita agendarCita(Cita cita) {

        // 1. Usamos OpenFeign para preguntar si el PACIENTE existe
        PacienteDTO paciente = pacienteClient.getPacienteById(cita.getPacienteId());
        if (paciente == null) {
            throw new RuntimeException("Error: El paciente con ID " + cita.getPacienteId() + " no existe.");
        }

        // 2. Usamos OpenFeign para preguntar si el MÉDICO existe
        MedicoDTO medico = medicoClient.getMedicoById(cita.getMedicoId());
        if (medico == null) {
            throw new RuntimeException("Error: El médico con ID " + cita.getMedicoId() + " no existe.");
        }

        // 3. Si ambos existen, guardamos la cita
        cita.setEstado("PROGRAMADA");
        return citaRepository.save(cita);
    }
}