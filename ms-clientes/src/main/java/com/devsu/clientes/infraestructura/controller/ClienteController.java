package com.devsu.clientes.infraestructura.controller;

import com.devsu.clientes.aplicacion.ClienteService;
import com.devsu.clientes.infraestructura.request.ClienteActualizacionParcialRequest;
import com.devsu.clientes.infraestructura.request.ClienteRequest;
import com.devsu.clientes.infraestructura.response.ClienteResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService servicioClientes;

    @PostMapping
    public ResponseEntity<ClienteResponse> crear(@Valid @RequestBody ClienteRequest solicitud) {
        ClienteResponse creado = ClienteResponse.desdeDominio(
                servicioClientes.crearCliente(solicitud.convertirADominio()));
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{clienteId}")
                .buildAndExpand(creado.id())
                .toUri();
        return ResponseEntity.created(ubicacion).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listar() {
        return ResponseEntity.ok(servicioClientes.listarTodos()
                .stream()
                .map(ClienteResponse::desdeDominio)
                .toList());
    }

    @GetMapping("/{clienteId}")
        public ResponseEntity<ClienteResponse> obtener(@PathVariable Long clienteId) {
        return ResponseEntity.ok(ClienteResponse.desdeDominio(
                servicioClientes.buscarPorClienteId(clienteId)));
    }

    @PutMapping("/{clienteId}")
    public ResponseEntity<ClienteResponse> actualizar(@PathVariable Long clienteId,
                                                      @Valid @RequestBody ClienteRequest solicitud) {
        return ResponseEntity.ok(ClienteResponse.desdeDominio(
                servicioClientes.actualizar(clienteId, solicitud.convertirADominio())));
    }

    @PatchMapping("/{clienteId}")
    public ResponseEntity<ClienteResponse> actualizarParcialmente(
            @PathVariable Long clienteId,
            @Valid @RequestBody ClienteActualizacionParcialRequest solicitud) {
        return ResponseEntity.ok(ClienteResponse.desdeDominio(
                servicioClientes.actualizarParcialmente(clienteId, solicitud.convertirADominio())));
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long clienteId) {
        servicioClientes.eliminar(clienteId);
        return ResponseEntity.noContent().build();
    }
}
