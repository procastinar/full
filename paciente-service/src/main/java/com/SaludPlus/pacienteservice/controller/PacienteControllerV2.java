package com.SaludPlus.pacienteservice.controller;

import com.SaludPlus.pacienteservice.model.Paciente;
import com.SaludPlus.pacienteservice.service.PacienteService;
import com.SaludPlus.pacienteservice.assembler.PacienteModelAssembler;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/v2/pacientes")
@Tag(name = "Pacientes V2 (HATEOAS)", description = "Operaciones con pacientes incluyendo enlaces hipermedia")
public class PacienteControllerV2 {

    @Autowired
    private PacienteService service;

    @Autowired
    private PacienteModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Paciente>> listarTodos() {
        List<EntityModel<Paciente>> pacientes = service.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(pacientes,
                linkTo(methodOn(PacienteControllerV2.class).listarTodos()).withSelfRel()
        );
    }

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Paciente> obtenerPorId(@PathVariable Long id) {
        Optional<Paciente> paciente = service.obtenerPorId(id);

        if (paciente.isPresent()) {
            return assembler.toModel(paciente.get());
        } else {
            throw new RuntimeException("Paciente no encontrado");
        }
    }
}