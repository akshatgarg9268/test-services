package com.veritel.test_services.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class ApiErrorHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Object> handleValidation(MethodArgumentNotValidException ex) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "validation_failed");
    body.put("fields", ex.getBindingResult().getFieldErrors().stream()
        .collect(Collectors.toMap(
          fe -> fe.getField(),
          fe -> fe.getDefaultMessage(),
          (a,b) -> a,
          LinkedHashMap::new
        )));
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
  }
}
