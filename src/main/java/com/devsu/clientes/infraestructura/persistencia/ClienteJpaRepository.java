package com.devsu.clientes.infraestructura.persistencia;


import com.devsu.clientes.dominio.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteJpaRepository extends JpaRepository<Cliente, Long> {

    @Query("select count(cliente) > 0 from Cliente cliente where cliente.identificacion = :identificacion")
    boolean existePorIdentificacion(@Param("identificacion") String identificacion);

}