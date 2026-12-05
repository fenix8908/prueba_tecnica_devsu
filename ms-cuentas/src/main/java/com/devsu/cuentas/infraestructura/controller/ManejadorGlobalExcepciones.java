package com.devsu.cuentas.infraestructura.controller;

import com.devsu.cuentas.aplicacion.excepciones.CuentaNoEncontradaException;
import com.devsu.cuentas.aplicacion.excepciones.NumeroCuentaDuplicadoException;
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
