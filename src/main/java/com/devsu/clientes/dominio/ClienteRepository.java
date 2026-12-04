package com.devsu.clientes.dominio;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {

    Cliente guardar(Cliente cliente);
    List<Cliente> buscarTodos();
    Optional<Cliente> buscarPorId(Long identificador);
}