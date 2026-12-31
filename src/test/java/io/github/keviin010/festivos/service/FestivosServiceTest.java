package io.github.keviin010.festivos.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.keviin010.festivos.dto.Festivo;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class FestivosServiceTest {

    private final FestivosService service = new FestivosService();

    @Test
    void calculaElDomingoDePascuaDe2027() {
        assertEquals(LocalDate.of(2027, 3, 28), service.domingoDePascua(2027));
    }

    @Test
    void devuelveLosDieciochoFestivosDe2027() {
        List<LocalDate> esperados = List.of(
                LocalDate.of(2027, 1, 1),
                LocalDate.of(2027, 1, 11),
                LocalDate.of(2027, 3, 22),
                LocalDate.of(2027, 3, 25),
                LocalDate.of(2027, 3, 26),
                LocalDate.of(2027, 5, 1),
                LocalDate.of(2027, 5, 10),
                LocalDate.of(2027, 5, 31),
                LocalDate.of(2027, 6, 7),
                LocalDate.of(2027, 7, 5),
                LocalDate.of(2027, 7, 20),
                LocalDate.of(2027, 8, 7),
                LocalDate.of(2027, 8, 16),
                LocalDate.of(2027, 10, 18),
                LocalDate.of(2027, 11, 1),
                LocalDate.of(2027, 11, 15),
                LocalDate.of(2027, 12, 8),
                LocalDate.of(2027, 12, 25));

        List<LocalDate> obtenidos = service.festivosDelAnio(2027).stream()
                .map(Festivo::fecha)
                .toList();

        assertEquals(esperados, obtenidos);
    }

    @Test
    void trasladaReyesMagosAlLunes() {
        assertTrue(service.buscar(LocalDate.of(2027, 1, 6)).isEmpty());
        assertEquals("Día de los Reyes Magos",
                service.buscar(LocalDate.of(2027, 1, 11)).orElseThrow().nombre());
    }

    @Test
    void elProximoFestivoDespuesDeNavidadEsAnioNuevo() {
        Festivo proximo = service.proximoFestivo(LocalDate.of(2027, 12, 26));
        assertEquals(LocalDate.of(2028, 1, 1), proximo.fecha());
    }

    @Test
    void rechazaAniosFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> service.festivosDelAnio(1900));
    }
}
