package com.SaludPlus.pacienteservice.assembler;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import com.SaludPlus.pacienteservice.controller.EspecialidadControllerV2;
import com.SaludPlus.pacienteservice.model.Especialidad;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

@Component
public class EspecialidadModelAssembler implements RepresentationModelAssembler<Especialidad, EntityModel<Especialidad>> {

    @Override
    public EntityModel<Especialidad> toModel(Especialidad especialidad) {
        return EntityModel.of(especialidad,
                linkTo(methodOn(EspecialidadControllerV2.class).getEspecialidadByCodigo(especialidad.getCodigo())).withSelfRel(),
                linkTo(methodOn(EspecialidadControllerV2.class).getAllEspecialidades()).withRel("especialidades"));
    }
}