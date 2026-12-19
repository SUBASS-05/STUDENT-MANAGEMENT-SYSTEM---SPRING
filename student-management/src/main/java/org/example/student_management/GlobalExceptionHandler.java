package org.example.student_management;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<List<String>> handleResponseStatusException(ResponseStatusException ex){
        return new ResponseEntity<>(
                List.of(ex.getMessage()),
                ex.getStatusCode()
        );
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<List<String>> handleNullPointerException(NullPointerException ex){
        return new ResponseEntity<>(
                List.of("An unexpected null value error occured"),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFoundException(StudentNotFoundException ex){

        ErrorResponse error = new ErrorResponse(
          HttpStatus.NOT_FOUND.value(), List.of(ex.getMessage())
        );

        return new ResponseEntity<>(
              error, HttpStatus.NOT_FOUND
            );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidException(MethodArgumentNotValidException ex){

        List<String> message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.toList());

        ErrorResponse error = new ErrorResponse(
          HttpStatus.BAD_REQUEST.value(),
                message
        );

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST
        );
    }
}
