package com.devsu.cuentas.dominio;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MovimientoDominioRepository {

    Movimiento guardar(Movimiento movimiento);
    List<Movimiento> buscarTodos();
    Optional<Movimiento> buscarPorId(Long identificador);
    Optional<Movimiento> buscarUltimoPorCuenta(Long cuentaId);
    List<Movimiento> buscarPorCuentaEntreFechas(Long cuentaId, LocalDateTime desde, LocalDateTime hasta);

}
