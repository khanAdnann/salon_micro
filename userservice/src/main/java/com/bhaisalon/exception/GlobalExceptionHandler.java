package com.bhaisalon.exception;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.bhaisalon.payload.response.ExceptionResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(Exception ex,WebRequest request  ) {
        ExceptionResponse   response = new ExceptionResponse(ex.getMessage(),    request.getDescription(false), LocalDate.now());
        return ResponseEntity.ok(response);
    }

}
