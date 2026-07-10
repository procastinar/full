package com.SaludPlus.pacienteservice;

import com.SaludPlus.pacienteservice.model.Especialidad;
import com.SaludPlus.pacienteservice.model.Paciente;
import com.SaludPlus.pacienteservice.service.EspecialidadService;
import com.SaludPlus.pacienteservice.service.PacienteService;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("dev")
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private EspecialidadService especialidadService;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        for (int i = 0; i < 20; i++) {
            Paciente paciente = new Paciente();
            paciente.setRut(faker.idNumber().valid());
            paciente.setNombre(faker.name().firstName());
            paciente.setApellido(faker.name().lastName());
            paciente.setEdad(faker.number().numberBetween(18, 90));
            pacienteService.registrarPaciente(paciente);
        }
        System.out.println("¡DataFaker terminó de crear los 20 pacientes falsos!");

        if (especialidadService.findAll().isEmpty()) {
            Especialidad e1 = new Especialidad(); e1.setCodigo("MED-GEN"); e1.setNombre("Medicina General");
            especialidadService.save(e1);

            Especialidad e2 = new Especialidad(); e2.setCodigo("PED"); e2.setNombre("Pediatría");
            especialidadService.save(e2);

            Especialidad e3 = new Especialidad(); e3.setCodigo("CAR"); e3.setNombre("Cardiología");
            especialidadService.save(e3);

            Especialidad e4 = new Especialidad(); e4.setCodigo("NEU"); e4.setNombre("Neurología");
            especialidadService.save(e4);

            Especialidad e5 = new Especialidad(); e5.setCodigo("TRA"); e5.setNombre("Traumatología");
            especialidadService.save(e5);

            System.out.println("¡Las 5 Especialidades médicas de prueba fueron creadas!");
        }
    }
}