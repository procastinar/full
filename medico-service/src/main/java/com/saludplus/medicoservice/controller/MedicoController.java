package com.saludplus.medicoservice.controller;

import com.saludplus.medicoservice.model.Medico;
import com.saludplus.medicoservice.service.MedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService medicoService;

    @PostMapping
    public ResponseEntity<Medico> crearMedico(@RequestBody Medico medico) {
        return new ResponseEntity<>(medicoService.guardarMedico(medico), HttpStatus.CREATED);
    }
}