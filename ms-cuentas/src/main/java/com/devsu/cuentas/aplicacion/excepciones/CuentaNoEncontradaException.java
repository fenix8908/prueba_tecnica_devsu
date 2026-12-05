package com.devsu.cuentas.aplicacion.excepciones;

public class CuentaNoEncontradaException extends RuntimeException {

    public CuentaNoEncontradaException(Long cuentaId) {
        super("No existe una cuenta con cuentaId " + cuentaId);
    }
}
