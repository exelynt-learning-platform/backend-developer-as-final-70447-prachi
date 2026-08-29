package com.example.booking.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(NotFoundException.class) 
 ResponseEntity<?> notFound(NotFoundException e)
 {
	 return ResponseEntity.status(404).body(Map.of("error",e.getMessage()));
	}
 @ExceptionHandler(BadRequestException.class) ResponseEntity<?> bad(BadRequestException e)
 {
	 return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));
  }
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e)
 {
  Map<String,String> m=new LinkedHashMap<>();
  for (org.springframework.validation.FieldError x : e.getBindingResult().getFieldErrors())
  {
   m.put(x.getField(), x.getDefaultMessage());
  }
  return ResponseEntity.badRequest().body(Map.of("error","Validation failed","fields",m));
 }
}
