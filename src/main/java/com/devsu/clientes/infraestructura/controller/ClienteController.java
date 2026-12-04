package com.devsu.clientes.infraestructura.controller;

import com.devsu.clientes.aplicacion.ClienteService;
import com.devsu.clientes.dominio.Cliente;
import com.devsu.clientes.infraestructura.request.ClienteRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService servicioClientes;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> crear(@Valid @RequestBody ClienteRequest solicitud) {
        return convertirADto(servicioClientes.crearCliente(solicitud.convertirADominio()));
    }


    private Map<String, Object> convertirADto(Cliente cliente) {
        return Map.of("id", cliente.getIdentificador(),
                "clienteId", cliente.getIdentificadorCliente()
                , "nombre", cliente.getNombre()
                , "genero", String.valueOf(cliente.getGenero())
                , "edad", cliente.getEdad()
                , "identificacion", cliente.getIdentificacion()
                , "direccion", String.valueOf(cliente.getDireccion())
                , "telefono", String.valueOf(cliente.getTelefono())
                , "estado", cliente.getEstado());
    }
}
