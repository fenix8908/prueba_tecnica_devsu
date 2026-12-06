package com.devsu.cuentas.dominio;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    private Long identificador;
    @Column(name = "cliente_id", nullable = false, unique = true)
    private String identificadorCliente;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private Boolean estado;

    public boolean puedeOperar() {
        return Boolean.TRUE.equals(estado);
    }
}
