package com.devsu.cuentas.infraestructura.persistencia;

import com.devsu.cuentas.dominio.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MovimientoJpaRepository extends JpaRepository<Movimiento, Long> {

    @Query("select movimiento from Movimiento movimiento where movimiento.cuenta.identificador = :cuentaId "
            + "order by movimiento.identificador desc limit 1")
    Optional<Movimiento> buscarUltimoPorCuenta(@Param("cuentaId") Long cuentaId);

    @Query("select movimiento from Movimiento movimiento where movimiento.cuenta.identificador = :cuentaId "
            + "and movimiento.fecha >= :desde and movimiento.fecha < :hasta order by movimiento.fecha")
    List<Movimiento> buscarPorCuentaEntreFechas(@Param("cuentaId") Long cuentaId,
                                                @Param("desde") LocalDateTime desde,
                                                @Param("hasta") LocalDateTime hasta);

}
