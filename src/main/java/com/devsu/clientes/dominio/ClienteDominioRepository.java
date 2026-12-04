package com.devsu.clientes.dominio;

import java.util.List;
import java.util.Optional;

public interface ClienteDominioRepository {

    Cliente guardar(Cliente cliente);
    List<Cliente> buscarTodos();
    boolean existePorIdentificacion(String identificacion);
}