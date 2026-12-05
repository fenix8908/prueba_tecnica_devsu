package com.devsu.cuentas.dominio;

import java.math.BigDecimal;

public enum TipoMovimiento {
    DEPOSITO,
    RETIRO;

    public static TipoMovimiento segunValor(BigDecimal valor) {
        return valor.signum() < 0 ? RETIRO : DEPOSITO;
    }
}
