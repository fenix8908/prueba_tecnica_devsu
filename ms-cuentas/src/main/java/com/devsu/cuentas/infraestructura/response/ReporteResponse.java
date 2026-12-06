package com.devsu.cuentas.infraestructura.response;

import com.devsu.cuentas.dominio.EstadoCuenta;

import java.time.LocalDate;
import java.util.List;

public record ReporteResponse(String clienteId,
                              String cliente,
                              LocalDate fechaInicio,
                              LocalDate fechaFin,
                              List<CuentaReporteResponse> cuentas) {

    public static ReporteResponse desdeDominio(EstadoCuenta estadoCuenta) {
        List<CuentaReporteResponse> cuentas = estadoCuenta.cuentas()
                .stream()
                .map(CuentaReporteResponse::desdeDominio)
                .toList();
        return new ReporteResponse(
                estadoCuenta.cliente().getIdentificadorCliente(),
                estadoCuenta.cliente().getNombre(),
                estadoCuenta.fechaInicio(),
                estadoCuenta.fechaFin(),
                cuentas);
    }
}
