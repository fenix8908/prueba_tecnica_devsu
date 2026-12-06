package com.devsu.cuentas.aplicacion;

import com.devsu.cuentas.aplicacion.excepciones.CuentaInactivaException;
import com.devsu.cuentas.aplicacion.excepciones.CuentaNoEncontradaException;
import com.devsu.cuentas.aplicacion.excepciones.MovimientoNoEditableException;
import com.devsu.cuentas.aplicacion.excepciones.MovimientoNoEncontradoException;
import com.devsu.cuentas.aplicacion.excepciones.SaldoNoDisponibleException;
import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.CuentaDominioRepository;
import com.devsu.cuentas.dominio.Movimiento;
import com.devsu.cuentas.dominio.MovimientoDominioRepository;
import com.devsu.cuentas.dominio.TipoMovimiento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MovimientoService {

    private final MovimientoDominioRepository repositorio;
    private final CuentaDominioRepository repositorioCuentas;

    public Movimiento registrarMovimiento(String numeroCuenta, BigDecimal valor) {
        Cuenta cuenta = repositorioCuentas.buscarPorNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNoEncontradaException(numeroCuenta));
        if (!cuenta.puedeOperar()) {
            throw new CuentaInactivaException(numeroCuenta);
        }
        if (!cuenta.tieneSaldoPara(valor)) {
            throw new SaldoNoDisponibleException();
        }
        cuenta.aplicarMovimiento(valor);
        repositorioCuentas.guardar(cuenta);

        Movimiento movimiento = Movimiento.builder()
                .fecha(LocalDateTime.now())
                .tipoMovimiento(TipoMovimiento.segunValor(valor))
                .valor(valor)
                .saldo(cuenta.getSaldoDisponible())
                .cuenta(cuenta)
                .build();
        return repositorio.guardar(movimiento);
    }

    public Movimiento actualizarMovimiento(Long movimientoId, BigDecimal nuevoValor) {
        Movimiento movimiento = repositorio.buscarPorId(movimientoId)
                .orElseThrow(() -> new MovimientoNoEncontradoException(movimientoId));
        Cuenta cuenta = movimiento.getCuenta();
        validarEsUltimoMovimiento(movimiento, cuenta);
        if (!cuenta.puedeOperar()) {
            throw new CuentaInactivaException(cuenta.getNumeroCuenta());
        }
        BigDecimal diferencia = nuevoValor.subtract(movimiento.getValor());
        if (!cuenta.tieneSaldoPara(diferencia)) {
            throw new SaldoNoDisponibleException();
        }
        cuenta.aplicarMovimiento(diferencia);
        repositorioCuentas.guardar(cuenta);

        movimiento.setValor(nuevoValor);
        movimiento.setTipoMovimiento(TipoMovimiento.segunValor(nuevoValor));
        movimiento.setSaldo(cuenta.getSaldoDisponible());
        return repositorio.guardar(movimiento);
    }

    @Transactional(readOnly = true)
    public List<Movimiento> listarTodos() {
        return repositorio.buscarTodos();
    }

    @Transactional(readOnly = true)
    public Movimiento buscarPorMovimientoId(Long movimientoId) {
        return repositorio.buscarPorId(movimientoId)
                .orElseThrow(() -> new MovimientoNoEncontradoException(movimientoId));
    }

    private void validarEsUltimoMovimiento(Movimiento movimiento, Cuenta cuenta) {
        boolean esUltimo = repositorio.buscarUltimoPorCuenta(cuenta.getIdentificador())
                .map(ultimo -> ultimo.getIdentificador().equals(movimiento.getIdentificador()))
                .orElse(false);
        if (!esUltimo) {
            throw new MovimientoNoEditableException(movimiento.getIdentificador());
        }
    }
}
