package com.libraryManagementApp.exception;

import com.libraryManagementApp.customException.*;
import com.libraryManagementApp.customException.IllegalArgumentException;
import com.libraryManagementApp.response.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {


    @ExceptionHandler(IdNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleIdNotFoundException(IdNotFoundException e1) {

        String message = e1.getMessage();

        ExceptionResponse exceptionResponse = new ExceptionResponse(message , false);

        return new ResponseEntity<ExceptionResponse>(exceptionResponse , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<ExceptionResponse> handleAlreadyExistException(AlreadyExistException a1) {

        String message = a1.getMessage();

        ExceptionResponse exceptionResponse = new ExceptionResponse(message , false);

        return new ResponseEntity<ExceptionResponse>(exceptionResponse , HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(NameNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNameNotFoundException(NameNotFoundException n1) {

        String message = n1.getMessage();

        ExceptionResponse exceptionResponse = new ExceptionResponse(message , false);

        return new ResponseEntity<>(exceptionResponse , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String , String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException m1) {

        Map<String , String> exceptionMessages = new HashMap<>();

        m1.getBindingResult().getAllErrors().forEach(objectError -> {

            String filed = ((FieldError) objectError).getField();
            String value = objectError.getDefaultMessage();
            exceptionMessages.put(filed , value);
        });

        return new ResponseEntity<Map<String , String>>(exceptionMessages , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse> handleIllegalArgumentException(IllegalArgumentException e1) {

        String message = e1.getMessage();

        ExceptionResponse exceptionResponse = new ExceptionResponse(message,false);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }

    @ExceptionHandler(DirectoryNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleDirectoryNotFoundException(DirectoryNotFoundException d1) {

        String message = d1.getMessage();
        ExceptionResponse exceptionResponse = new ExceptionResponse(message,false);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }

    @ExceptionHandler(KeyDeleteException.class)
    public ResponseEntity<ExceptionResponse> handleKeyDeleteException(KeyDeleteException k1) {

        String message = k1.getMessage();
        ExceptionResponse exceptionResponse = new ExceptionResponse(message,false);
        return new ResponseEntity<>(exceptionResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RecoveryException.class)
    public ResponseEntity<ExceptionResponse> handleRecoveryException(RecoveryException r1) {

        String message = r1.getMessage();

        ExceptionResponse exceptionResponse = new ExceptionResponse(message,false);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }
}