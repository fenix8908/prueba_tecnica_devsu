package com.devsu.cuentas.dominio;

import java.util.List;
import java.util.Optional;

public interface CuentaDominioRepository {

    Cuenta guardar(Cuenta cuenta);
    List<Cuenta> buscarTodas();
    boolean existePorNumeroCuenta(String numeroCuenta);
    Optional<Cuenta> buscarPorId(Long identificador);
    Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta);
    List<Cuenta> buscarPorIdentificadorCliente(String identificadorCliente);

}
