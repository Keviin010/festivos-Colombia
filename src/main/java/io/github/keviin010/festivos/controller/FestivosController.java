package io.github.keviin010.festivos.controller;

import io.github.keviin010.festivos.dto.ConsultaFecha;
import io.github.keviin010.festivos.dto.Festivo;
import io.github.keviin010.festivos.service.FestivosService;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/festivos")
public class FestivosController {

    private static final ZoneId ZONA_COLOMBIA = ZoneId.of("America/Bogota");

    private final FestivosService festivosService;

    public FestivosController(FestivosService festivosService) {
        this.festivosService = festivosService;
    }

    @GetMapping("/{anio}")
    public List<Festivo> listar(@PathVariable int anio) {
        return festivosService.festivosDelAnio(anio);
    }

    @GetMapping("/consultar")
    public ConsultaFecha consultar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        Optional<Festivo> festivo = festivosService.buscar(fecha);
        return new ConsultaFecha(fecha, festivo.isPresent(), festivo.map(Festivo::nombre).orElse(null));
    }

    @GetMapping("/proximo")
    public Festivo proximo() {
        return festivosService.proximoFestivo(LocalDate.now(ZONA_COLOMBIA));
    }
}
