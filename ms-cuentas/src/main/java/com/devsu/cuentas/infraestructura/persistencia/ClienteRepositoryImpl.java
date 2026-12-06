package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Cliente;
import com.devsu.cuentas.dominio.ClienteDominioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements ClienteDominioRepository {

    private final ClienteJpaRepository repositorioJpa;

    @Override
    public Cliente guardar(Cliente cliente) {
        return repositorioJpa.save(cliente);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long identificador) {
        return repositorioJpa.findById(identificador);
    }

    @Override
    public Optional<Cliente> buscarPorIdentificadorCliente(String identificadorCliente) {
        return repositorioJpa.buscarPorIdentificadorCliente(identificadorCliente);
    }

    @Override
    public void eliminarPorId(Long identificador) {
        repositorioJpa.deleteById(identificador);
    }

}
