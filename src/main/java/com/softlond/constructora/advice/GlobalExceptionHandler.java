package com.softlond.constructora.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.softlond.constructora.DTO.ApiResponse;
import com.softlond.constructora.exception.MaterialNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaterialNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleMaterialNotFoundException(MaterialNotFoundException ex,
            WebRequest request) {
        ApiResponse<Object> response = new ApiResponse<>(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                "Material no encontrado - ID: " + ex.getId(),
                request.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // @ExceptionHandler(ConstruccionAlreadyExistsException.class)
    // public ResponseEntity<ApiResponse<String>>
    // handleConstruccionAlreadyExistsException(ConstruccionAlreadyExistsException
    // ex, HttpServletRequest request) {
    // ApiResponse<String> response = new
    // ApiResponse<>(HttpStatus.BAD_REQUEST.value(), "Error", ex.getMessage(),
    // request.getRequestURI());
    // return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    // }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex, WebRequest request) {
        ApiResponse<Object> response = new ApiResponse<>(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
