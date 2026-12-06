package com.devsu.cuentas.aplicacion.excepciones;

public class RangoFechasInvalidoException extends RuntimeException {

    public RangoFechasInvalidoException(String mensaje) {
        super(mensaje);
    }
}
