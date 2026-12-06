package com.devsu.cuentas.aplicacion;

import com.devsu.cuentas.aplicacion.excepciones.ClienteInactivoException;
import com.devsu.cuentas.aplicacion.excepciones.ClienteNoEncontradoException;
import com.devsu.cuentas.aplicacion.excepciones.CuentaNoEncontradaException;
import com.devsu.cuentas.aplicacion.excepciones.NumeroCuentaDuplicadoException;
import com.devsu.cuentas.dominio.Cliente;
import com.devsu.cuentas.dominio.ClienteDominioRepository;
import com.devsu.cuentas.dominio.Cuenta;
import com.devsu.cuentas.dominio.CuentaDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class CuentaService {

    private final CuentaDominioRepository repositorio;
    private final ClienteDominioRepository repositorioClientes;

    public Cuenta crearCuenta(Cuenta cuenta) {
        validarClienteActivo(cuenta.getIdentificadorCliente());
        validarNumeroCuentaDisponible(cuenta.getNumeroCuenta());
        cuenta.setSaldoDisponible(cuenta.getSaldoInicial());
        if (cuenta.getEstado() == null) {
            cuenta.setEstado(true);
        }
        return repositorio.guardar(cuenta);
    }

    @Transactional(readOnly = true)
    public List<Cuenta> listarTodas() {
        return repositorio.buscarTodas();
    }

    @Transactional(readOnly = true)
    public Cuenta buscarPorCuentaId(Long cuentaId) {
        return obtenerExistente(cuentaId);
    }

    public Cuenta actualizar(Long cuentaId, Cuenta datosNuevos) {
        Cuenta existente = obtenerExistente(cuentaId);
        if (!existente.getNumeroCuenta().equals(datosNuevos.getNumeroCuenta())) {
            validarNumeroCuentaDisponible(datosNuevos.getNumeroCuenta());
        }
        if (!existente.getIdentificadorCliente().equals(datosNuevos.getIdentificadorCliente())) {
            validarClienteActivo(datosNuevos.getIdentificadorCliente());
        }
        existente.setNumeroCuenta(datosNuevos.getNumeroCuenta());
        existente.setTipoCuenta(datosNuevos.getTipoCuenta());
        existente.setIdentificadorCliente(datosNuevos.getIdentificadorCliente());
        existente.setEstado(datosNuevos.getEstado() == null || datosNuevos.getEstado());
        return repositorio.guardar(existente);
    }

    public Cuenta actualizarParcialmente(Long cuentaId, Cuenta cambios) {
        Cuenta existente = obtenerExistente(cuentaId);
        if (cambios.getNumeroCuenta() != null
                && !Objects.equals(existente.getNumeroCuenta(), cambios.getNumeroCuenta())) {
            validarNumeroCuentaDisponible(cambios.getNumeroCuenta());
        }
        if (cambios.getIdentificadorCliente() != null
                && !Objects.equals(existente.getIdentificadorCliente(), cambios.getIdentificadorCliente())) {
            validarClienteActivo(cambios.getIdentificadorCliente());
        }
        if (cambios.getNumeroCuenta() != null) existente.setNumeroCuenta(cambios.getNumeroCuenta());
        if (cambios.getTipoCuenta() != null) existente.setTipoCuenta(cambios.getTipoCuenta());
        if (cambios.getIdentificadorCliente() != null) existente.setIdentificadorCliente(cambios.getIdentificadorCliente());
        if (cambios.getEstado() != null) existente.setEstado(cambios.getEstado());
        return repositorio.guardar(existente);
    }

    private Cuenta obtenerExistente(Long cuentaId) {
        return repositorio.buscarPorId(cuentaId)
                .orElseThrow(() -> new CuentaNoEncontradaException(cuentaId));
    }

    private void validarNumeroCuentaDisponible(String numeroCuenta) {
        if (repositorio.existePorNumeroCuenta(numeroCuenta)) {
            throw new NumeroCuentaDuplicadoException(numeroCuenta);
        }
    }

    private void validarClienteActivo(String clienteId) {
        Cliente cliente = repositorioClientes.buscarPorIdentificadorCliente(clienteId)
                .orElseThrow(() -> new ClienteNoEncontradoException(clienteId));
        if (!cliente.puedeOperar()) {
            throw new ClienteInactivoException(clienteId);
        }
    }
}
