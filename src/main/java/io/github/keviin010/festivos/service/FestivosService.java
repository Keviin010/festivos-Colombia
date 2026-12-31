package io.github.keviin010.festivos.service;

import io.github.keviin010.festivos.dto.Festivo;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Calcula los festivos de Colombia según la Ley 51 de 1983 (Ley Emiliani).
 */
@Service
public class FestivosService {

    private static final int ANIO_MINIMO = 1984;
    private static final int ANIO_MAXIMO = 2100;

    public List<Festivo> festivosDelAnio(int anio) {
        validarAnio(anio);
        LocalDate pascua = domingoDePascua(anio);
        List<Festivo> festivos = new ArrayList<>();

        festivos.add(new Festivo(LocalDate.of(anio, 1, 1), "Año Nuevo"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 1, 6)), "Día de los Reyes Magos"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 3, 19)), "Día de San José"));
        festivos.add(new Festivo(pascua.minusDays(3), "Jueves Santo"));
        festivos.add(new Festivo(pascua.minusDays(2), "Viernes Santo"));
        festivos.add(new Festivo(LocalDate.of(anio, 5, 1), "Día del Trabajo"));
        festivos.add(new Festivo(alLunes(pascua.plusDays(39)), "Ascensión del Señor"));
        festivos.add(new Festivo(alLunes(pascua.plusDays(60)), "Corpus Christi"));
        festivos.add(new Festivo(alLunes(pascua.plusDays(68)), "Sagrado Corazón de Jesús"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 6, 29)), "San Pedro y San Pablo"));
        festivos.add(new Festivo(LocalDate.of(anio, 7, 20), "Día de la Independencia"));
        festivos.add(new Festivo(LocalDate.of(anio, 8, 7), "Batalla de Boyacá"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 8, 15)), "La Asunción de la Virgen"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 10, 12)), "Día de la Raza"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 11, 1)), "Día de Todos los Santos"));
        festivos.add(new Festivo(alLunes(LocalDate.of(anio, 11, 11)), "Independencia de Cartagena"));
        festivos.add(new Festivo(LocalDate.of(anio, 12, 8), "Día de la Inmaculada Concepción"));
        festivos.add(new Festivo(LocalDate.of(anio, 12, 25), "Navidad"));

        festivos.sort(Comparator.comparing(Festivo::fecha));
        return List.copyOf(festivos);
    }

    public Optional<Festivo> buscar(LocalDate fecha) {
        return festivosDelAnio(fecha.getYear()).stream()
                .filter(festivo -> festivo.fecha().equals(fecha))
                .findFirst();
    }

    public Festivo proximoFestivo(LocalDate desde) {
        return festivosDelAnio(desde.getYear()).stream()
                .filter(festivo -> !festivo.fecha().isBefore(desde))
                .findFirst()
                .orElseGet(() -> festivosDelAnio(desde.getYear() + 1).get(0));
    }

    private void validarAnio(int anio) {
        if (anio < ANIO_MINIMO || anio > ANIO_MAXIMO) {
            throw new IllegalArgumentException(
                    "El año debe estar entre " + ANIO_MINIMO + " y " + ANIO_MAXIMO);
        }
    }

    private LocalDate alLunes(LocalDate fecha) {
        return fecha.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
    }

    /**
     * Domingo de Pascua con el algoritmo de Meeus, Jones y Butcher.
     */
    LocalDate domingoDePascua(int anio) {
        int a = anio % 19;
        int b = anio / 100;
        int c = anio % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 4;
        int k = c % 4;
        int l = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * l) / 451;
        int mes = (h + l - 7 * m + 114) / 31;
        int dia = ((h + l - 7 * m + 114) % 31) + 1;
        return LocalDate.of(anio, mes, dia);
    }
}
