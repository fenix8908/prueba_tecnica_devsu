package com.devsu.clientes.infraestructura.persistencia;

import com.devsu.clientes.dominio.Cliente;
import com.devsu.clientes.dominio.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements ClienteRepository {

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
    public List<Cliente> buscarTodos() {
        return repositorioJpa.findAll();
    }


}