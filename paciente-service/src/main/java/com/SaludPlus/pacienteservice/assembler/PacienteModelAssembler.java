package com.SaludPlus.pacienteservice.assembler;

import com.SaludPlus.pacienteservice.controller.PacienteControllerV2;
import com.SaludPlus.pacienteservice.model.Paciente;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class PacienteModelAssembler implements RepresentationModelAssembler<Paciente, EntityModel<Paciente>> {

    @Override
    public EntityModel<Paciente> toModel(Paciente paciente) {
        // Agrega el link hacia el paciente específico y otro link hacia la lista completa
        return EntityModel.of(paciente,
                linkTo(methodOn(PacienteControllerV2.class).obtenerPorId(paciente.getId())).withSelfRel(),
                linkTo(methodOn(PacienteControllerV2.class).listarTodos()).withRel("pacientes")
        );
    }
}