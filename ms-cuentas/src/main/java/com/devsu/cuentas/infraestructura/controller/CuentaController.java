package com.devsu.cuentas.infraestructura.controller;

import com.devsu.cuentas.aplicacion.CuentaService;
import com.devsu.cuentas.infraestructura.request.CuentaActualizacionParcialRequest;
import com.devsu.cuentas.infraestructura.request.CuentaRequest;
import com.devsu.cuentas.infraestructura.response.CuentaResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService servicioCuentas;

    @PostMapping
    public ResponseEntity<CuentaResponse> crear(@Valid @RequestBody CuentaRequest solicitud) {
        CuentaResponse creada = CuentaResponse.desdeDominio(
                servicioCuentas.crearCuenta(solicitud.convertirADominio()));
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{cuentaId}")
                .buildAndExpand(creada.id())
                .toUri();
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<CuentaResponse>> listar() {
        return ResponseEntity.ok(servicioCuentas.listarTodas()
                .stream()
                .map(CuentaResponse::desdeDominio)
                .toList());
    }

    @GetMapping("/{cuentaId}")
    public ResponseEntity<CuentaResponse> obtener(@PathVariable Long cuentaId) {
        return ResponseEntity.ok(CuentaResponse.desdeDominio(
                servicioCuentas.buscarPorCuentaId(cuentaId)));
    }

    @PutMapping("/{cuentaId}")
    public ResponseEntity<CuentaResponse> actualizar(@PathVariable Long cuentaId,
                                                     @Valid @RequestBody CuentaRequest solicitud) {
        return ResponseEntity.ok(CuentaResponse.desdeDominio(
                servicioCuentas.actualizar(cuentaId, solicitud.convertirADominio())));
    }

    @PatchMapping("/{cuentaId}")
    public ResponseEntity<CuentaResponse> actualizarParcialmente(
            @PathVariable Long cuentaId,
            @Valid @RequestBody CuentaActualizacionParcialRequest solicitud) {
        return ResponseEntity.ok(CuentaResponse.desdeDominio(
                servicioCuentas.actualizarParcialmente(cuentaId, solicitud.convertirADominio())));
    }
}
