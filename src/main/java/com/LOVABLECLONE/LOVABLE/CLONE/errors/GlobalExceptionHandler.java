package com.LOVABLECLONE.LOVABLE.CLONE.errors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> Badrequest(BadRequestException badRequestException){
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST,badRequestException.getMessage());
        log.error(apiError.toString(),badRequestException);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> NotFound(ResourceNotFoundException resourceNotFoundException){
        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND,resourceNotFoundException.getResourceName() +" with id " + resourceNotFoundException.getResourceId()+" is not found");
       log.error(apiError.toString(),resourceNotFoundException);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> methodargumentnotvalid(MethodArgumentNotValidException mv){
        List<ApiFieldErrors> apiFieldErrors = mv.getBindingResult().getFieldErrors().stream().map(error->new ApiFieldErrors(error.getField(),error.getDefaultMessage())).toList();
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST, "Input Validation Failed",apiFieldErrors);
        return ResponseEntity.status(apiError.status()).body(apiError);

    }
}
