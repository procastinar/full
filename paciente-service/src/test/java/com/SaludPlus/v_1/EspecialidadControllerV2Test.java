package com.SaludPlus.pacienteservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // Esto apaga la seguridad de Spring solo para pasar esta prueba
public class EspecialidadControllerV2Test {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testListarEspecialidades() throws Exception {
        mockMvc.perform(get("/api/v2/especialidades")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}