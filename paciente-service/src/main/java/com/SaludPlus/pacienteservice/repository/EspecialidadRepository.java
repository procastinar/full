package com.SaludPlus.pacienteservice.repository;

import com.SaludPlus.pacienteservice.model.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, String> {
    Especialidad findByCodigo(String codigo);
    void deleteByCodigo(String codigo);
}