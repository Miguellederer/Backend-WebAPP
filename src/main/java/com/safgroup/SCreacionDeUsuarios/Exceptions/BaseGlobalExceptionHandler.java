package com.safgroup.SCreacionDeUsuarios.Exceptions;


import java.util.HashMap;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import lombok.AllArgsConstructor;



@AllArgsConstructor
@RestControllerAdvice
public class BaseGlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
    
        String detailMessage = ex.getRootCause() != null ? ex.getRootCause().getMessage() : ex.getMessage();


        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("Message", "No se puede eliminar o actualizar el elemento porque tiene uno o mas elementos asociados");
        response.put("Error", detailMessage);

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
}
