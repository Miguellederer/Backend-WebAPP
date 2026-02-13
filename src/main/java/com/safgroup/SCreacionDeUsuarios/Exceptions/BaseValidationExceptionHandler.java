package com.safgroup.SCreacionDeUsuarios.Exceptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class BaseValidationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> notValid(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<String> errors = new ArrayList<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.add(err.getField() + ": " + err.getDefaultMessage()));
        // ex.getAllErrors().forEach(err -> errors.add(err err.getDefaultMessage()));
        // ex.getAllErrors().forEach(err -> errors.add(err.getDefaultMessage()));
        // Map<String, List<String>> result = new HashMap<>();
        Map<String, Object> result = new HashMap<>();
        String message = errors.size() > 1 ? "Han ocurridos varios errores" : "Ha ocurrido un error";
        result.put("Message", message);
        result.put("Errors", errors);
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }
}