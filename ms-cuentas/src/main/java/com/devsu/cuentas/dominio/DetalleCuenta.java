package com.devsu.cuentas.dominio;

import java.util.List;

public record DetalleCuenta(Cuenta cuenta, List<Movimiento> movimientos) {
}
