package com.SaludPlus.pacienteservice.service;

import com.SaludPlus.pacienteservice.model.Especialidad;
import com.SaludPlus.pacienteservice.repository.EspecialidadRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadService {

    @Autowired
    private EspecialidadRepository especialidadRepository;

    public List<Especialidad> findAll() {
        return especialidadRepository.findAll();
    }

    public Especialidad findByCodigo(String codigo) {
        return especialidadRepository.findByCodigo(codigo);
    }

    public Especialidad save(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Transactional
    public void deleteByCodigo(String codigo) {
        especialidadRepository.deleteByCodigo(codigo);
    }
}