package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CuentaJpaRepository extends JpaRepository<Cuenta, Long> {

    @Query("select count(cuenta) > 0 from Cuenta cuenta where cuenta.numeroCuenta = :numeroCuenta")
    boolean existePorNumeroCuenta(@Param("numeroCuenta") String numeroCuenta);

    @Query("select cuenta from Cuenta cuenta where cuenta.numeroCuenta = :numeroCuenta")
    Optional<Cuenta> buscarPorNumeroCuenta(@Param("numeroCuenta") String numeroCuenta);

    @Query("select cuenta from Cuenta cuenta where cuenta.identificadorCliente = :identificadorCliente")
    List<Cuenta> buscarPorIdentificadorCliente(@Param("identificadorCliente") String identificadorCliente);

}
