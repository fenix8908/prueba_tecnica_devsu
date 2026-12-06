package com.devsu.cuentas.infraestructura.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MovimientoRequest(@NotBlank(message = "El número de cuenta es obligatorio") String numeroCuenta,
                                @NotNull(message = "El valor es obligatorio") BigDecimal valor) {
}
