package com.csm.usermanagement.execption;

import com.csm.usermanagement.model.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandling {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseDTO> getException(RuntimeException ex){
        return ResponseEntity.
                status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseDTO("false", ex.getMessage(), null));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseDTO> getException(ResourceNotFoundException ex){
        return ResponseEntity.
                status(HttpStatus.NOT_FOUND)
                .body(new ResponseDTO("false", ex.getMessage(), null));
    }

    @ExceptionHandler(BusinessRuleViolation.class)
    public ResponseEntity<ResponseDTO> getException(BusinessRuleViolation ex){
        return ResponseEntity.
                status(HttpStatus.NOT_ACCEPTABLE)
                .body(new ResponseDTO("false", ex.getMessage(), null));
    }


    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<String> handle404() {
        return ResponseEntity.status(404).body("Not Found");
    }
}
