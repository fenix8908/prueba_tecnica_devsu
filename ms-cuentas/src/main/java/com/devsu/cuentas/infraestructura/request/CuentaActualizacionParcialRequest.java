package com.devsu.cuentas.infraestructura.request;

import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.TipoCuenta;
import jakarta.validation.constraints.Pattern;

public record CuentaActualizacionParcialRequest(
        @Pattern(regexp = ".*\\S.*", message = "El número de cuenta no puede estar vacío") String numeroCuenta,
        TipoCuenta tipoCuenta,
        Boolean estado,
        @Pattern(regexp = ".*\\S.*", message = "El clienteId no puede estar vacío") String clienteId) {

    public Cuenta convertirADominio() {
        return Cuenta.builder()
                .numeroCuenta(numeroCuenta)
                .tipoCuenta(tipoCuenta)
                .estado(estado)
                .identificadorCliente(clienteId)
                .build();
    }
}
