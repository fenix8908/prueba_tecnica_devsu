package com.devsu.cuentas.aplicacion;

import com.devsu.cuentas.aplicacion.excepciones.ClienteNoEncontradoException;
import com.devsu.cuentas.aplicacion.excepciones.RangoFechasInvalidoException;
import com.devsu.cuentas.dominio.Cliente;
import com.devsu.cuentas.dominio.ClienteDominioRepository;
import com.devsu.cuentas.dominio.CuentaDominioRepository;
import com.devsu.cuentas.dominio.DetalleCuenta;
import com.devsu.cuentas.dominio.EstadoCuenta;
import com.devsu.cuentas.dominio.MovimientoDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReporteService {

    private final ClienteDominioRepository repositorioClientes;
    private final CuentaDominioRepository repositorioCuentas;
    private final MovimientoDominioRepository repositorioMovimientos;

    public EstadoCuenta generarEstadoCuenta(String clienteId, LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio.isAfter(fechaFin)) {
            throw new RangoFechasInvalidoException("La fecha inicial no puede ser posterior a la fecha final");
        }
        Cliente cliente = repositorioClientes.buscarPorIdentificadorCliente(clienteId)
                .orElseThrow(() -> new ClienteNoEncontradoException(clienteId));

        LocalDateTime desde = fechaInicio.atStartOfDay();
        LocalDateTime hasta = fechaFin.plusDays(1).atStartOfDay();
        List<DetalleCuenta> cuentas = repositorioCuentas.buscarPorIdentificadorCliente(clienteId)
                .stream()
                .map(cuenta -> new DetalleCuenta(cuenta,
                        repositorioMovimientos.buscarPorCuentaEntreFechas(cuenta.getIdentificador(), desde, hasta)))
                .toList();
        return new EstadoCuenta(cliente, fechaInicio, fechaFin, cuentas);
    }
}
