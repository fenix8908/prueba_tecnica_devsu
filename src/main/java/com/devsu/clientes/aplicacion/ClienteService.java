package com.devsu.clientes.aplicacion;

import com.devsu.clientes.dominio.Cliente;
import com.devsu.clientes.dominio.ClienteDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteDominioRepository repositorio;
    private BCryptPasswordEncoder cifradorContrasenas = new BCryptPasswordEncoder();

    public Cliente crearCliente(Cliente cliente) {
        if (repositorio.existePorIdentificacion(cliente.getIdentificacion()))
            throw new IllegalArgumentException("La identificación ya esta registrada");
        cliente.setIdentificadorCliente(UUID.randomUUID().toString());
        cliente.setContrasena(cifradorContrasenas.encode(cliente.getContrasena()));
        cliente.setEstado(true);
        Cliente clienteGuardado = repositorio.guardar(cliente);
        return clienteGuardado;
    }
}
