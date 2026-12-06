package com.devsu.cuentas.infraestructura.controller;

import com.devsu.cuentas.aplicacion.excepciones.ClienteInactivoException;
import com.devsu.cuentas.aplicacion.excepciones.ClienteNoEncontradoException;
import com.devsu.cuentas.aplicacion.excepciones.CuentaInactivaException;
import com.devsu.cuentas.aplicacion.excepciones.CuentaNoEncontradaException;
import com.devsu.cuentas.aplicacion.excepciones.MovimientoNoEditableException;
import com.devsu.cuentas.aplicacion.excepciones.MovimientoNoEncontradoException;
import com.devsu.cuentas.aplicacion.excepciones.NumeroCuentaDuplicadoException;
import com.devsu.cuentas.aplicacion.excepciones.RangoFechasInvalidoException;
import com.devsu.cuentas.aplicacion.excepciones.SaldoNoDisponibleException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(CuentaNoEncontradaException.class)
    public ProblemDetail manejarNoEncontrada(CuentaNoEncontradaException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, excepcion.getMessage());
        problema.setTitle("Cuenta no encontrada");
        return problema;
    }

    @ExceptionHandler(NumeroCuentaDuplicadoException.class)
    public ProblemDetail manejarDuplicado(NumeroCuentaDuplicadoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, excepcion.getMessage());
        problema.setTitle("Número de cuenta duplicado");
        return problema;
    }

    @ExceptionHandler(MovimientoNoEncontradoException.class)
    public ProblemDetail manejarMovimientoNoEncontrado(MovimientoNoEncontradoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, excepcion.getMessage());
        problema.setTitle("Movimiento no encontrado");
        return problema;
    }

    @ExceptionHandler(MovimientoNoEditableException.class)
    public ProblemDetail manejarMovimientoNoEditable(MovimientoNoEditableException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, excepcion.getMessage());
        problema.setTitle("Movimiento no editable");
        return problema;
    }

    @ExceptionHandler(SaldoNoDisponibleException.class)
    public ProblemDetail manejarSaldoNoDisponible(SaldoNoDisponibleException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, excepcion.getMessage());
        problema.setTitle("Saldo no disponible");
        return problema;
    }

    @ExceptionHandler(CuentaInactivaException.class)
    public ProblemDetail manejarCuentaInactiva(CuentaInactivaException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, excepcion.getMessage());
        problema.setTitle("Cuenta inactiva");
        return problema;
    }

    @ExceptionHandler(ClienteNoEncontradoException.class)
    public ProblemDetail manejarClienteNoEncontrado(ClienteNoEncontradoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, excepcion.getMessage());
        problema.setTitle("Cliente no encontrado");
        return problema;
    }

    @ExceptionHandler(ClienteInactivoException.class)
    public ProblemDetail manejarClienteInactivo(ClienteInactivoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, excepcion.getMessage());
        problema.setTitle("Cliente inactivo");
        return problema;
    }

    @ExceptionHandler(RangoFechasInvalidoException.class)
    public ProblemDetail manejarRangoFechasInvalido(RangoFechasInvalidoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, excepcion.getMessage());
        problema.setTitle("Rango de fechas inválido");
        return problema;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail manejarValidacion(MethodArgumentNotValidException excepcion) {
        Map<String, String> errores = new LinkedHashMap<>();
        excepcion.getBindingResult().getFieldErrors()
                .forEach(error -> errores.putIfAbsent(error.getField(), error.getDefaultMessage()));
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                "La solicitud tiene campos inválidos");
        problema.setTitle("Error de validación");
        problema.setProperty("errores", errores);
        return problema;
    }
}
