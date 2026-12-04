package com.devsu.clientes.aplicacion.excepciones;

public class IdentificacionDuplicadaException extends RuntimeException {

    public IdentificacionDuplicadaException(String identificacion) {
        super("La identificación " + identificacion + " ya está registrada");
    }
}
