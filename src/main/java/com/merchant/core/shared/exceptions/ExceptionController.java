package com.merchant.core.shared.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ExceptionController {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<Map<String, Object>> handleApplicationExceptions(ApplicationException ex) {
        int statusCode = (ex.getStatusCode() > 0) ? ex.getStatusCode() : HttpStatus.BAD_REQUEST.value();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", statusCode);
        response.put("type", ex.getType());
        response.put("message", ex.getMessage());
        response.put("code", "BUSINESS_EXCEPTION");
        response.put("data", ex.getData());
        response.put("details", Map.of("exception", ex.getClass().getSimpleName()));

        return new ResponseEntity<>(response, HttpStatus.valueOf(statusCode));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<Map<String, String>> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> Map.of(
                        "field", fieldError.getField(),
                        "message", fieldError.getDefaultMessage()
                ))
                .toList();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("type", "ValidationError");
        response.put("message", "The submitted data is not valid");
        response.put("code", "VALIDATION_EXCEPTION");
        response.put("data", null);
        response.put("details", Map.of("errors", errors));

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleEmptyOrInvalidDtoBody(HttpMessageNotReadableException ex) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("type", "InvalidRequestBody");
        response.put("message", "The request body is empty or malformed");
        response.put("code", "REQUEST_EXCEPTION");
        response.put("data", null);
        response.put("details", Map.of("error", ex.getMessage()));

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    private Map<String, Object> buildErrorInfo(Throwable ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("exception", ex.getClass().getSimpleName());
        error.put("message", ex.getMessage());
        if (ex.getCause() != null) {
            error.put("cause", ex.getCause().getClass().getSimpleName() + ": " + ex.getCause().getMessage());
        }
        return error;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleUnexpected(Exception ex) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("type", "INTERNAL_SERVER_ERROR");
        response.put("message", "Internal error occurred");
        response.put("code", "GLOBAL_EXCEPTION");
        response.put("data", null);
        response.put("details", buildErrorInfo(ex));

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}