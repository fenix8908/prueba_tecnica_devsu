package com.devsu.clientes.infraestructura.request;

import com.devsu.clientes.dominio.Cliente;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

/**
 * Cuerpo del PATCH: todos los campos son opcionales; los que lleguen en null no se modifican.
 * Si un campo obligatorio del dominio llega, no puede venir vacío.
 */
public record ClienteActualizacionParcialRequest(
        @Pattern(regexp = ".*\\S.*", message = "El nombre no puede estar vacío") String nombre,
        String genero,
        @Min(value = 0, message = "La edad no puede ser negativa") Integer edad,
        @Pattern(regexp = ".*\\S.*", message = "La identificación no puede estar vacía") String identificacion,
        String direccion,
        String telefono,
        @Pattern(regexp = ".*\\S.*", message = "La contraseña no puede estar vacía") String contrasena,
        Boolean estado) {

    public Cliente convertirADominio() {
        return Cliente.builder()
                .nombre(nombre)
                .genero(genero)
                .edad(edad)
                .identificacion(identificacion)
                .direccion(direccion)
                .telefono(telefono)
                .contrasena(contrasena)
                .estado(estado)
                .build();
    }
}
