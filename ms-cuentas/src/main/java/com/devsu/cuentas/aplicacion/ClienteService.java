package com.devsu.cuentas.aplicacion;

import com.devsu.cuentas.dominio.Cliente;
import com.devsu.cuentas.dominio.ClienteDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteDominioRepository repositorio;

    public Cliente guardarCliente(Cliente cliente) {
        return repositorio.guardar(cliente);
    }

    public void eliminarCliente(Long clienteId) {
        repositorio.eliminarPorId(clienteId);
    }
}
