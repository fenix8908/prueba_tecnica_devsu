package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.CuentaDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CuentaRepositoryImpl implements CuentaDominioRepository {

    private final CuentaJpaRepository repositorioJpa;

    @Override
    public Cuenta guardar(Cuenta cuenta) {
        return repositorioJpa.save(cuenta);
    }

    @Override
    public List<Cuenta> buscarTodas() {
        return repositorioJpa.findAll();
    }

    @Override
    public boolean existePorNumeroCuenta(String numeroCuenta) {
        return repositorioJpa.existePorNumeroCuenta(numeroCuenta);
    }

    @Override
    public Optional<Cuenta> buscarPorId(Long identificador) {
        return repositorioJpa.findById(identificador);
    }

    @Override
    public Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta) {
        return repositorioJpa.buscarPorNumeroCuenta(numeroCuenta);
    }

    @Override
    public List<Cuenta> buscarPorIdentificadorCliente(String identificadorCliente) {
        return repositorioJpa.buscarPorIdentificadorCliente(identificadorCliente);
    }

}
