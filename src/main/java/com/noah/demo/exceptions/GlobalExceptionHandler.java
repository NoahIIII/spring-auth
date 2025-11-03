package com.noah.demo.exceptions;

import com.noah.demo.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        // Handle @Valid validation errors (field-level)
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<List<Map<String, String>>>> handleValidationExceptions(
                        MethodArgumentNotValidException ex) {

                List<Map<String, String>> errors = ex.getBindingResult().getFieldErrors().stream()
                                .map(error -> Map.of(
                                                "field", error.getField(),
                                                "message", error.getDefaultMessage()))
                                .collect(Collectors.toList());

                ApiResponse<List<Map<String, String>>> response = ApiResponse.error("Validation failed", errors);
                return ResponseEntity.badRequest().body(response);
        }

        // Handle custom field validation exception
        @ExceptionHandler(FieldValidationException.class)
        public ResponseEntity<ApiResponse<List<Map<String, String>>>> handleFieldValidation(
                        FieldValidationException ex) {

                List<Map<String, String>> errors = List.of(
                                Map.of(
                                                "field", ex.getField(),
                                                "message", ex.getMessage()));

                ApiResponse<List<Map<String, String>>> response = ApiResponse.error(ex.getMessage(), errors);
                return ResponseEntity.badRequest().body(response);
        }

        @ExceptionHandler(NotFoundException.class)
        public ResponseEntity<ApiResponse<Object>> handleNotFound(NotFoundException ex) {
                ApiResponse<Object> response = ApiResponse.error(ex.getMessage(), null);
                return ResponseEntity.status(ex.getStatus()).body(response);
        }

        // Handle general exceptions

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse<Object>> handleAllExceptions(Exception ex) {
                ApiResponse<Object> response = ApiResponse.error(
                                "Something went wrong",
                                null);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
}
