package com.devsu.cuentas.aplicacion.excepciones;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(String clienteId) {
        super("No existe un cliente con clienteId " + clienteId);
    }
}
