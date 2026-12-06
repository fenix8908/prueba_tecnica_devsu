package com.devsu.cuentas.infraestructura.response;

import com.devsu.cuentas.dominio.Movimiento;
import com.devsu.cuentas.dominio.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimientoResponse(Long id,
                                 LocalDateTime fecha,
                                 TipoMovimiento tipoMovimiento,
                                 BigDecimal valor,
                                 BigDecimal saldo,
                                 String numeroCuenta) {

    public static MovimientoResponse desdeDominio(Movimiento movimiento) {
        return new MovimientoResponse(
                movimiento.getIdentificador(),
                movimiento.getFecha(),
                movimiento.getTipoMovimiento(),
                movimiento.getValor(),
                movimiento.getSaldo(),
                movimiento.getCuenta().getNumeroCuenta());
    }
}
