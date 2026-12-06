package com.devsu.cuentas.infraestructura.response;

import com.devsu.cuentas.dominio.Movimiento;
import com.devsu.cuentas.dominio.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimientoReporteResponse(LocalDateTime fecha,
                                        TipoMovimiento tipoMovimiento,
                                        BigDecimal valor,
                                        BigDecimal saldo) {

    public static MovimientoReporteResponse desdeDominio(Movimiento movimiento) {
        return new MovimientoReporteResponse(
                movimiento.getFecha(),
                movimiento.getTipoMovimiento(),
                movimiento.getValor(),
                movimiento.getSaldo());
    }
}
