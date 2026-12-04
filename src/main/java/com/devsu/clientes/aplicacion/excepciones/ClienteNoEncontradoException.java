package com.devsu.clientes.aplicacion.excepciones;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(Long clienteId) {
        super("No existe un cliente con clienteId " + clienteId);
    }
}
