package io.github.keviin010.festivos.dto;

import java.time.LocalDate;

public record ConsultaFecha(LocalDate fecha, boolean festivo, String nombre) {
}
