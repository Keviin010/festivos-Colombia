package io.github.keviin010.festivos.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class FestivosControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listaLosFestivosDe2027() throws Exception {
        mockMvc.perform(get("/api/festivos/2027"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(18))
                .andExpect(jsonPath("$[0].fecha").value("2027-01-01"))
                .andExpect(jsonPath("$[0].nombre").value("Año Nuevo"));
    }

    @Test
    void consultaSiUnaFechaEsFestivo() throws Exception {
        mockMvc.perform(get("/api/festivos/consultar").param("fecha", "2027-01-11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.festivo").value(true))
                .andExpect(jsonPath("$.nombre").value("Día de los Reyes Magos"));
    }

    @Test
    void respondeErrorConUnAnioNoValido() throws Exception {
        mockMvc.perform(get("/api/festivos/1900"))
                .andExpect(status().isBadRequest());
    }
}
