package com.devsu.cuentas.aplicacion.excepciones;

public class MovimientoNoEncontradoException extends RuntimeException {

    public MovimientoNoEncontradoException(Long movimientoId) {
        super("No existe un movimiento con movimientoId " + movimientoId);
    }
}
