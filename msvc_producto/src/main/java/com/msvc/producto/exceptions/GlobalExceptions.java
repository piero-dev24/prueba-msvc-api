package com.msvc.producto.exceptions;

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


@ExceptionHandler(RuntimeException.class)
@ResponseStatus(HttpStatus.NOT_FOUND)
public Mono<Map<String, Object>> handleRuntime(RuntimeException ex) {

    Map<String, Object> error = new HashMap<>();

    error.put("status", 404);
    error.put("message", ex.getMessage());
    error.put("timestamp", LocalDateTime.now().toString());

    return Mono.just(error);
}

}
