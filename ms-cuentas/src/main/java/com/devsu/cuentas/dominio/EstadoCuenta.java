package com.devsu.cuentas.dominio;

import java.time.LocalDate;
import java.util.List;

public record EstadoCuenta(Cliente cliente,
                           LocalDate fechaInicio,
                           LocalDate fechaFin,
                           List<DetalleCuenta> cuentas) {
}
