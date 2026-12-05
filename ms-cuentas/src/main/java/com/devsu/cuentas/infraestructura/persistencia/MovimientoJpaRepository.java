package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovimientoJpaRepository extends JpaRepository<Movimiento, Long> {

}
