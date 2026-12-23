package com.example.student_service_jpa.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(UserDetailsAlreadyExist.class)
    public ResponseEntity<String> handleUserDetailsAlreadyExist(UserDetailsAlreadyExist ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(UserDetailsNotPresent.class)
    public ResponseEntity<String> handleUserDetailsNotPresent(UserDetailsNotPresent ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
