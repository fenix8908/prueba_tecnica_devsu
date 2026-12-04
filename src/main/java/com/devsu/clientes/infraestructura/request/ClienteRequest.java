package com.devsu.clientes.infraestructura.request;


import com.devsu.clientes.dominio.Cliente;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(@NotBlank(message = "El nombre es obligatorio") String nombre,
                             String genero,
                             @Min(value = 0, message = "La edad no puede ser negativa") Integer edad,
                             @NotBlank(message = "La identificación es obligatoria") String identificacion,
                             String direccion,
                             String telefono,
                             @NotBlank(message = "La contraseña es obligatoria") String contrasena,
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
                .estado(estado == null || estado)
                .build();
    }
}