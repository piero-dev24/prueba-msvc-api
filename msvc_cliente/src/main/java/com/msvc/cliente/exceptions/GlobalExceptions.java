package com.msvc.cliente.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptions {

     @ExceptionHandler(WebExchangeBindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Mono<Map<String, Object>> handleValidationErrors(WebExchangeBindException ex) {
        
        Map<String, Object> errors = new HashMap<>();
        
        // Extrae todos los mensajes de validación
        List<String> messages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList()); 

        errors.put("status", 400);
        errors.put("errors", messages);
        errors.put("timestamp", LocalDateTime.now().toString());

        return Mono.just(errors);
    }



    @ExceptionHandler(CustomerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(CustomerNotFoundException ex) {
        return Map.of(
            "error",   "Cliente no encontrado",
            "message", ex.getMessage()
        );
    }

    @ExceptionHandler(CustomerInactiveException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Map<String, String> handleInactive(CustomerInactiveException ex) {
        return Map.of(
            "error",   "Cliente inactivo",
            "message", ex.getMessage()
        );
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleRuntime(RuntimeException ex) {
        return Map.of(
            "error",   "Error en la solicitud",
            "message", ex.getMessage()
        );
    }




}
