package com.devsu.cuentas.dominio;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cuentas")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identificador;
    @Column(name = "numero_cuenta", nullable = false, unique = true)
    private String numeroCuenta;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_cuenta", nullable = false)
    private TipoCuenta tipoCuenta;
    @Column(name = "saldo_inicial", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoInicial;
    @Column(name = "saldo_disponible", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoDisponible;
    @Column(nullable = false)
    @Builder.Default
    private Boolean estado = true;
    @Column(name = "cliente_id", nullable = false)
    private String identificadorCliente;

    public void desactivar() {
        this.estado = false;
    }

    public boolean puedeOperar() {
        return Boolean.TRUE.equals(estado);
    }

    public boolean tieneSaldoPara(BigDecimal valor) {
        return saldoDisponible.add(valor).signum() >= 0;
    }

    public void aplicarMovimiento(BigDecimal valor) {
        this.saldoDisponible = saldoDisponible.add(valor);
    }
}
