package com.devsu.cuentas.aplicacion.excepciones;

public class NumeroCuentaDuplicadoException extends RuntimeException {

    public NumeroCuentaDuplicadoException(String numeroCuenta) {
        super("El número de cuenta " + numeroCuenta + " ya está registrado");
    }
}
