package com.devsu.cuentas.infraestructura.controller;

import com.devsu.cuentas.aplicacion.ReporteService;
import com.devsu.cuentas.aplicacion.excepciones.RangoFechasInvalidoException;
import com.devsu.cuentas.infraestructura.response.ReporteResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService servicioReportes;

    @GetMapping
    public ResponseEntity<ReporteResponse> generar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) List<LocalDate> fecha,
            @RequestParam String cliente) {
        if (fecha.size() != 2) {
            throw new RangoFechasInvalidoException("El parámetro fecha debe tener dos fechas inicio y fin");
        }
        return ResponseEntity.ok(ReporteResponse.desdeDominio(
                servicioReportes.generarEstadoCuenta(cliente, fecha.get(0), fecha.get(1))));
    }
}
