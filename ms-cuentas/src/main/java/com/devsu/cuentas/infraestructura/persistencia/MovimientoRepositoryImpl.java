package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Movimiento;
import com.devsu.cuentas.dominio.MovimientoDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MovimientoRepositoryImpl implements MovimientoDominioRepository {

    private final MovimientoJpaRepository repositorioJpa;

    @Override
    public Movimiento guardar(Movimiento movimiento) {
        return repositorioJpa.save(movimiento);
    }

    @Override
    public List<Movimiento> buscarTodos() {
        return repositorioJpa.findAll();
    }

    @Override
    public Optional<Movimiento> buscarPorId(Long identificador) {
        return repositorioJpa.findById(identificador);
    }

    @Override
    public Optional<Movimiento> buscarUltimoPorCuenta(Long cuentaId) {
        return repositorioJpa.buscarUltimoPorCuenta(cuentaId);
    }

    @Override
    public List<Movimiento> buscarPorCuentaEntreFechas(Long cuentaId, LocalDateTime desde, LocalDateTime hasta) {
        return repositorioJpa.buscarPorCuentaEntreFechas(cuentaId, desde, hasta);
    }

}
