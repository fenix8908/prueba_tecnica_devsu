package com.devsu.cuentas.dominio;

import java.util.List;
import java.util.Optional;

public interface MovimientoDominioRepository {

    Movimiento guardar(Movimiento movimiento);
    List<Movimiento> buscarTodos();
    Optional<Movimiento> buscarPorId(Long identificador);

}
