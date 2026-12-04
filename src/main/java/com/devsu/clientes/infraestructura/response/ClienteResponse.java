package com.devsu.clientes.infraestructura.response;

import com.devsu.clientes.dominio.Cliente;

/**
 * Representación pública del cliente. Nunca expone la contraseña.
 */
public record ClienteResponse(Long id,
                              String clienteId,
                              String nombre,
                              String genero,
                              Integer edad,
                              String identificacion,
                              String direccion,
                              String telefono,
                              Boolean estado) {

    public static ClienteResponse desdeDominio(Cliente cliente) {
        return new ClienteResponse(
                cliente.getIdentificador(),
                cliente.getIdentificadorCliente(),
                cliente.getNombre(),
                cliente.getGenero(),
                cliente.getEdad(),
                cliente.getIdentificacion(),
                cliente.getDireccion(),
                cliente.getTelefono(),
                cliente.getEstado());
    }
}
