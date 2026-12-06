package com.devsu.cuentas.infraestructura.response;

import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.DetalleCuenta;
import com.devsu.cuentas.dominio.TipoCuenta;

import java.math.BigDecimal;
import java.util.List;

public record CuentaReporteResponse(String numeroCuenta,
                                    TipoCuenta tipoCuenta,
                                    BigDecimal saldoInicial,
                                    BigDecimal saldoDisponible,
                                    Boolean estado,
                                    List<MovimientoReporteResponse> movimientos) {

    public static CuentaReporteResponse desdeDominio(DetalleCuenta detalle) {
        Cuenta cuenta = detalle.cuenta();
        List<MovimientoReporteResponse> movimientos = detalle.movimientos()
                .stream()
                .map(MovimientoReporteResponse::desdeDominio)
                .toList();
        return new CuentaReporteResponse(
                cuenta.getNumeroCuenta(),
                cuenta.getTipoCuenta(),
                cuenta.getSaldoInicial(),
                cuenta.getSaldoDisponible(),
                cuenta.getEstado(),
                movimientos);
    }
}
