package com.devsu.cuentas.infraestructura.request;

import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.TipoCuenta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CuentaRequest(@NotBlank(message = "El número de cuenta es obligatorio") String numeroCuenta,
                            @NotNull(message = "El tipo de cuenta es obligatorio") TipoCuenta tipoCuenta,
                            @NotNull(message = "El saldo inicial es obligatorio")
                            @PositiveOrZero(message = "El saldo inicial no puede ser negativo") BigDecimal saldoInicial,
                            Boolean estado,
                            @NotBlank(message = "El clienteId es obligatorio") String clienteId) {

    public Cuenta convertirADominio() {
        return Cuenta.builder()
                .numeroCuenta(numeroCuenta)
                .tipoCuenta(tipoCuenta)
                .saldoInicial(saldoInicial)
                .estado(estado == null || estado)
                .identificadorCliente(clienteId)
                .build();
    }
}
