package com.devsu.cuentas.aplicacion.excepciones;

public class CuentaInactivaException extends RuntimeException {

    public CuentaInactivaException(String numeroCuenta) {
        super("La cuenta " + numeroCuenta + " está inactiva");
    }
}
