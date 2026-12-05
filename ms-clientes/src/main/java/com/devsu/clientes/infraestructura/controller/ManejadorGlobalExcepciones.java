package com.devsu.clientes.infraestructura.controller;

import com.devsu.clientes.aplicacion.excepciones.ClienteNoEncontradoException;
import com.devsu.clientes.aplicacion.excepciones.IdentificacionDuplicadaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Traduce las excepciones a respuestas HTTP con formato estándar ProblemDetail (RFC 9457).
 */
@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(ClienteNoEncontradoException.class)
    public ProblemDetail manejarNoEncontrado(ClienteNoEncontradoException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, excepcion.getMessage());
        problema.setTitle("Cliente no encontrado");
        return problema;
    }

    @ExceptionHandler(IdentificacionDuplicadaException.class)
    public ProblemDetail manejarDuplicado(IdentificacionDuplicadaException excepcion) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, excepcion.getMessage());
        problema.setTitle("Identificación duplicada");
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
