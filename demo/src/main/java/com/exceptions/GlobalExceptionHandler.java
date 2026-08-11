package com.exceptions;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
        @ExceptionHandler(LoginException.class)
        public ResponseEntity<Map<String,Object>> handleLoginException(LoginException ex){
                Map<String,Object> body = new HashMap<>();
                body.put("timestamp", LocalDateTime.now());
                body.put("status",HttpStatus.UNAUTHORIZED.value());
                body.put("error", HttpStatus.UNAUTHORIZED.getReasonPhrase());
                body.put("message", ex.getMessage());
                return ResponseEntity.status(401).body(body);               
        }

        @ExceptionHandler(CreateUserException.class)
        public ResponseEntity<Map<String,Object>> handleCreateUserException(CreateUserException ex){
                Map<String,Object> body = new HashMap<>();
                body.put("timestamp", LocalDateTime.now());
                body.put("status",HttpStatus.BAD_REQUEST.value());
                body.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
                body.put("message", ex.getMessage());
                return ResponseEntity.status(400).body(body);   
        }

}
