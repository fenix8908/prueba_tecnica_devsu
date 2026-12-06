package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteJpaRepository extends JpaRepository<Cliente, Long> {

    @Query("select cliente from Cliente cliente where cliente.identificadorCliente = :identificadorCliente")
    Optional<Cliente> buscarPorIdentificadorCliente(@Param("identificadorCliente") String identificadorCliente);

}
