package com.SaludPlus.pacienteservice.controller;

import com.SaludPlus.pacienteservice.assembler.EspecialidadModelAssembler;
import com.SaludPlus.pacienteservice.model.Especialidad;
import com.SaludPlus.pacienteservice.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v2/especialidades")
public class EspecialidadControllerV2 {

    @Autowired
    private EspecialidadService especialidadService;

    @Autowired
    private EspecialidadModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Especialidad>> getAllEspecialidades() {
        List<EntityModel<Especialidad>> especialidades = especialidadService.findAll().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(especialidades,
                linkTo(methodOn(EspecialidadControllerV2.class).getAllEspecialidades()).withSelfRel());
    }

    @GetMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Especialidad> getEspecialidadByCodigo(@PathVariable String codigo) {
        Especialidad especialidad = especialidadService.findByCodigo(codigo);
        return assembler.toModel(especialidad);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Especialidad>> createEspecialidad(@RequestBody Especialidad especialidad) {
        Especialidad newEspecialidad = especialidadService.save(especialidad);
        return ResponseEntity
                .created(linkTo(methodOn(EspecialidadControllerV2.class).getEspecialidadByCodigo(newEspecialidad.getCodigo())).toUri())
                .body(assembler.toModel(newEspecialidad));
    }

    @PutMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Especialidad>> updateEspecialidad(@PathVariable String codigo, @RequestBody Especialidad especialidad) {
        especialidad.setCodigo(codigo);
        Especialidad updatedEspecialidad = especialidadService.save(especialidad);
        return ResponseEntity.ok(assembler.toModel(updatedEspecialidad));
    }

    @DeleteMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<?> deleteEspecialidad(@PathVariable String codigo) {
        especialidadService.deleteByCodigo(codigo);
        return ResponseEntity.noContent().build();
    }
}