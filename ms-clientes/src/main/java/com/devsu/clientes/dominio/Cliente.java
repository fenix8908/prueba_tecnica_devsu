package com.devsu.clientes.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente extends Persona {

    @Column(name = "cliente_id", nullable = false, unique = true)
    private String identificadorCliente; // Clave única de negocio
    @Column(nullable = false)
    private String contrasena; // BCrypt
    @Column(nullable = false)
    @Builder.Default
    private Boolean estado = true;

    public void desactivar() {
        this.estado = false;
    }

    public boolean puedeOperar() {
        return Boolean.TRUE.equals(estado);
    }
}