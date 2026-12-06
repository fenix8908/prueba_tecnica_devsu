package com.devsu.cuentas.infraestructura.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MovimientoActualizacionRequest(@NotNull(message = "El valor es obligatorio") BigDecimal valor) {
}
