package com.splitfacil.web;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*;
import java.util.*; import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> validation(MethodArgumentNotValidException ex){
    var errs = ex.getBindingResult().getFieldErrors().stream()
      .collect(Collectors.groupingBy(e->e.getField(), Collectors.mapping(e->e.getDefaultMessage(), Collectors.toList())));
    return ResponseEntity.badRequest().body(Map.of("error","validation_failed","details",errs));
  }
  @ExceptionHandler(NoSuchElementException.class)
  public ResponseEntity<?> notFound(NoSuchElementException ex){ return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","not_found")); }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<?> generic(Exception ex){ return ResponseEntity.status(500).body(Map.of("error","internal_error","message",ex.getMessage())); }
}
