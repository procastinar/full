package com.saludplus.medicoservice.service;

import com.saludplus.medicoservice.model.Medico;
import com.saludplus.medicoservice.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public Medico guardarMedico(Medico medico) {
        return medicoRepository.save(medico);
    }
}