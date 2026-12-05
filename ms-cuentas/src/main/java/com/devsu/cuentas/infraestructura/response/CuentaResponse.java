package com.devsu.cuentas.infraestructura.response;

import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.TipoCuenta;

import java.math.BigDecimal;

public record CuentaResponse(Long id,
                             String numeroCuenta,
                             TipoCuenta tipoCuenta,
                             BigDecimal saldoInicial,
                             BigDecimal saldoDisponible,
                             Boolean estado,
                             String clienteId) {

    public static CuentaResponse desdeDominio(Cuenta cuenta) {
        return new CuentaResponse(
                cuenta.getIdentificador(),
                cuenta.getNumeroCuenta(),
                cuenta.getTipoCuenta(),
                cuenta.getSaldoInicial(),
                cuenta.getSaldoDisponible(),
                cuenta.getEstado(),
                cuenta.getIdentificadorCliente());
    }
}
