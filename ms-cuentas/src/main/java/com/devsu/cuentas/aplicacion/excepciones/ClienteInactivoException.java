package com.devsu.cuentas.aplicacion.excepciones;

public class ClienteInactivoException extends RuntimeException {

    public ClienteInactivoException(String clienteId) {
        super("El cliente " + clienteId + " está inactivo");
    }
}
