package com.exception.pratice.exception;

import org.hibernate.boot.models.annotations.internal.OneToManyJpaAnnotation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<Map<String, Object>> haldelexception(MethodArgumentNotValidException ex){
       Map <String, Object> responce=new HashMap<>();
responce.put("status", HttpStatus.BAD_REQUEST.value());
responce.put("message", "Valdation failed");

Map <String, String> errors=new HashMap<>();
ex.getBindingResult().getFieldErrors().forEach(err->errors.put(err.getField(),err.getDefaultMessage()));
   responce.put("error", errors);
   return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responce);
   }

@ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handelusernotfound(UserNotFoundException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.NOT_FOUND.value());
        response.put("error", "User Not Found");
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }
@ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<Map<String, Object>> Dublicatehandling(UserAlreadyExistException ex){
       Map<String, Object> responce=new HashMap<>();
       responce.put("timestamp",LocalDateTime.now());
       responce.put("status", HttpStatus.NOT_FOUND.value());
       responce.put("message", ex.getMessage());

       return new ResponseEntity<>(responce, HttpStatus.NOT_FOUND);
}
}
