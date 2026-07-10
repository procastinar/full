package com.SaludPlus.pacienteservice.controller;

import com.SaludPlus.pacienteservice.dto.AuthResponse;
import com.SaludPlus.pacienteservice.dto.LoginRequest;
import com.SaludPlus.pacienteservice.model.User;
import com.SaludPlus.pacienteservice.repository.UserRepository;
import com.SaludPlus.pacienteservice.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(token);
    }
}