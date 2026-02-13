package com.leandro.academic.config;

import com.leandro.academic.shared.exceptions.NotFoundException;
import com.leandro.academic.shared.model.ResponseWrapper;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ResponseWrapper<Void>> handleNotFoundException(NotFoundException ex) {
        return new ResponseWrapper<Void>(
                null,
                false,
                ex.getMessage()).createResponse(HttpStatus.NOT_FOUND);
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError)error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        ResponseWrapper<Map<String,String>> rw = new ResponseWrapper<>(
                errors,
                false,
                "Validation errors found"
        );

        return new ResponseEntity<>(rw, status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseWrapper<Void>> handleGlobalException(Exception ex) {
        return new ResponseWrapper<Void>(
                null,
                false,
                "Unexpected internal error"
        ).createResponse(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
