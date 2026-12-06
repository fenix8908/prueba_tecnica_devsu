package com.devsu.cuentas.aplicacion.excepciones;

public class MovimientoNoEditableException extends RuntimeException {

    public MovimientoNoEditableException(Long movimientoId) {
        super("El movimiento " + movimientoId + " no es el último de su cuenta y no se puede modificar");
    }
}
