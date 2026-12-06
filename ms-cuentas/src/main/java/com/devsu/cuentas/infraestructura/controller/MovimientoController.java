package com.devsu.cuentas.infraestructura.controller;

import com.devsu.cuentas.aplicacion.MovimientoService;
import com.devsu.cuentas.infraestructura.request.MovimientoActualizacionRequest;
import com.devsu.cuentas.infraestructura.request.MovimientoRequest;
import com.devsu.cuentas.infraestructura.response.MovimientoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService servicioMovimientos;

    @PostMapping
    public ResponseEntity<MovimientoResponse> registrar(@Valid @RequestBody MovimientoRequest solicitud) {
        MovimientoResponse registrado = MovimientoResponse.desdeDominio(
                servicioMovimientos.registrarMovimiento(solicitud.numeroCuenta(), solicitud.valor()));
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{movimientoId}")
                .buildAndExpand(registrado.id())
                .toUri();
        return ResponseEntity.created(ubicacion).body(registrado);
    }

    @GetMapping
    public ResponseEntity<List<MovimientoResponse>> listar() {
        return ResponseEntity.ok(servicioMovimientos.listarTodos()
                .stream()
                .map(MovimientoResponse::desdeDominio)
                .toList());
    }

    @GetMapping("/{movimientoId}")
    public ResponseEntity<MovimientoResponse> obtener(@PathVariable Long movimientoId) {
        return ResponseEntity.ok(MovimientoResponse.desdeDominio(
                servicioMovimientos.buscarPorMovimientoId(movimientoId)));
    }

    @PutMapping("/{movimientoId}")
    public ResponseEntity<MovimientoResponse> actualizar(@PathVariable Long movimientoId,
                                                         @Valid @RequestBody MovimientoActualizacionRequest solicitud) {
        return ResponseEntity.ok(MovimientoResponse.desdeDominio(
                servicioMovimientos.actualizarMovimiento(movimientoId, solicitud.valor())));
    }
}
