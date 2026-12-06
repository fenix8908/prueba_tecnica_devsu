package com.devsu.cuentas.infraestructura.mensajeria;

import com.devsu.cuentas.dominio.Cliente;

public record ClienteEvento(String clienteId,
                            Long id,
                            String nombre,
                            Boolean estado,
                            String tipo) {

    public Cliente convertirADominio() {
        return Cliente.builder()
                .identificador(id)
                .identificadorCliente(clienteId)
                .nombre(nombre)
                .estado(estado)
                .build();
    }
}
