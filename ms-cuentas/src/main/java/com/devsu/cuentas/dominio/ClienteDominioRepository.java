package com.devsu.cuentas.dominio;

import java.util.Optional;

public interface ClienteDominioRepository {

    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long identificador);
    Optional<Cliente> buscarPorIdentificadorCliente(String identificadorCliente);
    void eliminarPorId(Long identificador);

}
