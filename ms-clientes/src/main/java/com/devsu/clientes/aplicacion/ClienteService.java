package com.devsu.clientes.aplicacion;

import com.devsu.clientes.aplicacion.excepciones.ClienteNoEncontradoException;
import com.devsu.clientes.aplicacion.excepciones.IdentificacionDuplicadaException;
import com.devsu.clientes.dominio.Cliente;
import com.devsu.clientes.dominio.ClienteDominioRepository;
import com.devsu.clientes.dominio.ClienteEventoPublicador;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteDominioRepository repositorio;
    private final PasswordEncoder cifradorContrasenas;
    private final ClienteEventoPublicador publicadorEventos;

    public Cliente crearCliente(Cliente cliente) {
        validarIdentificacionDisponible(cliente.getIdentificacion());
        cliente.setIdentificadorCliente(UUID.randomUUID().toString());
        cliente.setContrasena(cifradorContrasenas.encode(cliente.getContrasena()));
        if (cliente.getEstado() == null) {
            cliente.setEstado(true);
        }
        Cliente clienteGuardado = repositorio.guardar(cliente);
        publicadorEventos.publicar(ClienteEventoPublicador.CLIENTE_CREADO, clienteGuardado);
        return clienteGuardado;
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return repositorio.buscarTodos();
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorClienteId(Long clienteId) {
        return obtenerExistente(clienteId);
    }

    /**
     * Reemplazo completo (PUT): todos los datos editables se sobrescriben con los recibidos.
     */
    public Cliente actualizar(Long clienteId, Cliente datosNuevos) {
        Cliente existente = obtenerExistente(clienteId);
        if (!existente.getIdentificacion().equals(datosNuevos.getIdentificacion())) {
            validarIdentificacionDisponible(datosNuevos.getIdentificacion());
        }
        existente.setNombre(datosNuevos.getNombre());
        existente.setGenero(datosNuevos.getGenero());
        existente.setEdad(datosNuevos.getEdad());
        existente.setIdentificacion(datosNuevos.getIdentificacion());
        existente.setDireccion(datosNuevos.getDireccion());
        existente.setTelefono(datosNuevos.getTelefono());
        existente.setContrasena(cifradorContrasenas.encode(datosNuevos.getContrasena()));
        existente.setEstado(datosNuevos.getEstado() == null || datosNuevos.getEstado());
        Cliente clienteActualizado = repositorio.guardar(existente);
        publicadorEventos.publicar(ClienteEventoPublicador.CLIENTE_ACTUALIZADO, clienteActualizado);
        return clienteActualizado;
    }

    /**
     * Actualización parcial (PATCH): solo se modifican los campos que llegan con valor.
     */
    public Cliente actualizarParcialmente(Long clienteId, Cliente cambios) {
        Cliente existente = obtenerExistente(clienteId);
        if (cambios.getIdentificacion() != null
                && !Objects.equals(existente.getIdentificacion(), cambios.getIdentificacion())) {
            validarIdentificacionDisponible(cambios.getIdentificacion());
        }
        if (cambios.getNombre() != null) existente.setNombre(cambios.getNombre());
        if (cambios.getGenero() != null) existente.setGenero(cambios.getGenero());
        if (cambios.getEdad() != null) existente.setEdad(cambios.getEdad());
        if (cambios.getIdentificacion() != null) existente.setIdentificacion(cambios.getIdentificacion());
        if (cambios.getDireccion() != null) existente.setDireccion(cambios.getDireccion());
        if (cambios.getTelefono() != null) existente.setTelefono(cambios.getTelefono());
        if (cambios.getEstado() != null) existente.setEstado(cambios.getEstado());
        if (cambios.getContrasena() != null) {
            existente.setContrasena(cifradorContrasenas.encode(cambios.getContrasena()));
        }
        Cliente clienteActualizado = repositorio.guardar(existente);
        publicadorEventos.publicar(ClienteEventoPublicador.CLIENTE_ACTUALIZADO, clienteActualizado);
        return clienteActualizado;
    }

    public void eliminar(Long clienteId) {
        Cliente existente = obtenerExistente(clienteId);
        repositorio.eliminarPorId(existente.getIdentificador());
        publicadorEventos.publicar(ClienteEventoPublicador.CLIENTE_ELIMINADO, existente);
    }

    private Cliente obtenerExistente(Long clienteId) {
        return repositorio.buscarPorId(clienteId)
                .orElseThrow(() -> new ClienteNoEncontradoException(clienteId));
    }

    private void validarIdentificacionDisponible(String identificacion) {
        if (repositorio.existePorIdentificacion(identificacion)) {
            throw new IdentificacionDuplicadaException(identificacion);
        }
    }
}
