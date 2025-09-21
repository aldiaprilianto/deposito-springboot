package com.deposito.deposito.exception;

import com.deposito.deposito.dto.ApiResponse;
import com.deposito.deposito.dto.ErrorItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> resourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {
        ApiResponse<Void> body = ApiResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage(), null);
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<ErrorItem> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> new ErrorItem(err.getField(), err.getDefaultMessage()))
                .collect(Collectors.toList());
        ApiResponse<Void> body = ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), "Permintaan tidak valid", errors);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> globalExceptionHandler(Exception ex, WebRequest request) {
        ApiResponse<Void> body = ApiResponse.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), null);
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}