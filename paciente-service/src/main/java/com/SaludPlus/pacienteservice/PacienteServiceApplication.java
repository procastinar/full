package com.SaludPlus.pacienteservice;

import com.SaludPlus.pacienteservice.model.Role;
import com.SaludPlus.pacienteservice.model.User;
import com.SaludPlus.pacienteservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class PacienteServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PacienteServiceApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			// Revisa si el usuario admin NO existe para crearlo
			if (userRepository.findByUsername("admin").isEmpty()) {
				User admin = new User();
				admin.setUsername("admin");
				// Encriptamos la clave "1234" con BCrypt
				admin.setPassword(passwordEncoder.encode("1234"));

				// ¡AQUÍ ESTÁ LA LÍNEA MÁGICA QUE FALTABA! Le asignamos el rol:
				admin.setRole(Role.ROLE_ADMIN);

				userRepository.save(admin);
				System.out.println("==========================================");
				System.out.println("  ¡USUARIO ADMIN CREADO EXITOSAMENTE!  ");
				System.out.println("==========================================");
			}
		};
	}
}