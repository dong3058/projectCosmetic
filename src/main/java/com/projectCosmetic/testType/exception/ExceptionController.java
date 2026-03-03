package com.projectCosmetic.testType.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionController {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionControl(Exception e){
        return new ResponseEntity<>("unknown server error",HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<String> customExceptionControl(CustomException customException){
        return new ResponseEntity<>(customException.getMessage(),customException.getHttpStatus());
    }
}
