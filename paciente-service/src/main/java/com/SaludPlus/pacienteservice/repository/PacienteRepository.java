package com.SaludPlus.pacienteservice.repository;

import com.SaludPlus.pacienteservice.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}